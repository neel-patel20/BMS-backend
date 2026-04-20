package com.neel.opl.auth_service.service.implementation;

import com.neel.opl.auth_service.entity.PasswordResetToken;
import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.entity.ApprovalStatus;
import com.neel.opl.auth_service.myexceptions.AccountNotApprovedException;
import com.neel.opl.auth_service.myexceptions.NotFoundException;
import com.neel.opl.auth_service.proxy.*;
import com.neel.opl.auth_service.repository.PasswordResetTokenRepo;
import com.neel.opl.auth_service.repository.UsersRepo;
import com.neel.opl.auth_service.service.AuthService;
import com.neel.opl.auth_service.service.EmailService;
import com.neel.opl.auth_service.service.LockService;
import com.neel.opl.auth_service.service.MyUserDetailService;
import com.neel.opl.auth_service.service.PasswordHistoryService;
import com.neel.opl.auth_service.utility.JwtUtil;
import com.neel.opl.auth_service.utility.MapperUtils;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordResetTokenRepo passwordResetTokenRepo;

    @Autowired
    private MapperUtils mapperUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private MyUserDetailService myUserDetailService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailService emailService;

    @Autowired
    private LockService lockService;

    @Autowired
    private PasswordHistoryService passwordHistoryService;

    @Value("${app.reset-password.base-url}")
    private String resetPasswordBaseUrl;

    @Value("${app.reset-password.expiry-minutes}")
    private int expiryMinutes;

    @Override
    public Long signUp(SignUpReqProxy usersReqProxy) {
        Users usersEntity = mapperUtils.getUsersEntity(usersReqProxy);
        String encoded = passwordEncoder.encode(usersEntity.getPassword());
        usersEntity.setPassword(encoded);
        Users saved = usersRepo.save(usersEntity);
        passwordHistoryService.saveToHistory(saved.getId(), encoded);
        return saved.getId();
    }

    @Override
    public LoginResponse login(LoginReqProxy loginReqProxy) {
        Users user = usersRepo.findByEmail(loginReqProxy.getEmail())
                .orElseThrow(() -> new NotFoundException("No account found with email: " + loginReqProxy.getEmail(), HttpStatus.NOT_FOUND));

        lockService.checkLockStatus(user);

        if (user.getApprovalStatus() != ApprovalStatus.APPROVED) {
            throw new AccountNotApprovedException(user.getApprovalStatus());
        }

        try {
            Authentication authenticate = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginReqProxy.getEmail(), loginReqProxy.getPassword())
            );

            if (authenticate.isAuthenticated()) {
                lockService.resetFailedAttempts(user);

                UserDetails userDetails = myUserDetailService.loadUserByUsername(loginReqProxy.getEmail());
                LoginResponse loginResponse = new LoginResponse();
                loginResponse.setEmail(loginReqProxy.getEmail());
                loginResponse.setJwtToken(jwtUtil.generateToken(userDetails));
                return loginResponse;
            }

        } catch (BadCredentialsException e) {
            lockService.handleFailedAttempt(user);

            int remaining = LockService.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();
            if (remaining > 0) {
                throw new NotFoundException(
                        "Invalid credentials. " + remaining + " attempt(s) remaining before account is locked.",
                        HttpStatus.UNAUTHORIZED
                );
            } else {
                throw new NotFoundException(
                        "Account locked due to too many failed attempts. Try again after 1 hour.",
                        HttpStatus.LOCKED
                );
            }
        }

        throw new NotFoundException("Authentication failed", HttpStatus.UNAUTHORIZED);
    }

    @Override
    public String forgotPassword(String email) {
        Users user = usersRepo.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("No account found with email: " + email, HttpStatus.NOT_FOUND));

        passwordResetTokenRepo.deleteAllByUserId(user.getId());

        String token = UUID.randomUUID().toString();
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(expiryMinutes);
        passwordResetTokenRepo.save(new PasswordResetToken(token, user, expiry));

        String resetLink = resetPasswordBaseUrl + "?token=" + token;

        try {
            emailService.sendPasswordResetEmail(email, resetLink);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send reset email. Please try again later.");
        }

        return "Password reset link sent to " + email;
    }

    @Override
    public String resetPassword(ResetPasswordReq req) {
        PasswordResetToken resetToken = passwordResetTokenRepo.findByToken(req.getToken())
                .orElseThrow(() -> new NotFoundException("Invalid or expired reset token", HttpStatus.BAD_REQUEST));

        if (resetToken.isUsed()) {
            throw new NotFoundException("Reset token has already been used", HttpStatus.BAD_REQUEST);
        }

        if (resetToken.isExpired()) {
            passwordResetTokenRepo.delete(resetToken);
            throw new NotFoundException("Reset token has expired. Please request a new one.", HttpStatus.BAD_REQUEST);
        }

        Users user = resetToken.getUser();

        if (passwordHistoryService.isPasswordReused(user.getId(), req.getNewPassword())) {
            return "You cannot reuse your last 3 passwords.";
        }

        String encoded = passwordEncoder.encode(req.getNewPassword());
        user.setPassword(encoded);
        usersRepo.save(user);

        passwordHistoryService.saveToHistory(user.getId(), encoded);

        resetToken.setUsed(true);
        passwordResetTokenRepo.save(resetToken);

        return "Password reset successfully";
    }

    @Override
    public Boolean validateToken(String token) {
        String email = jwtUtil.extractUsername(token);
        Optional<Users> byEmail = usersRepo.findByEmail(email);

        if (byEmail.isEmpty()) return false;

        Users users = byEmail.get();
        Set<GrantedAuthority> authorities = Arrays.stream(users.getRoles().split(","))
                .map(String::trim)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());

        UserDetails userDetails = User.builder()
                .username(users.getEmail())
                .password(users.getPassword())
                .authorities(authorities)
                .build();

        return jwtUtil.validateToken(token, userDetails);
    }
}
