package com.neel.opl.auth_service.service.implementation;

import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.proxy.*;
import com.neel.opl.auth_service.repository.UsersRepo;
import com.neel.opl.auth_service.service.AuthService;
import com.neel.opl.auth_service.service.MyUserDetailService;
import com.neel.opl.auth_service.utility.JwtUtil;
import com.neel.opl.auth_service.utility.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UsersRepo usersRepo;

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

    private String otp;


    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    @Override
    public String signUp(SignUpReqProxy usersReqProxy) {
        Users usersEntity = mapperUtils.getUsersEntity(usersReqProxy);
        String encode = passwordEncoder.encode(usersEntity.getPassword());
        usersEntity.setPassword(encode);
        usersRepo.save(usersEntity);
        return "User added successfully";
    }

    @Override
    public LoginResponse login(LoginReqProxy loginReqProxy) {

        LoginResponse loginResponse= new LoginResponse();

        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginReqProxy.getEmail(), loginReqProxy.getPassword()));
        if(authenticate.isAuthenticated())
        {
            UserDetails userDetails = myUserDetailService.loadUserByUsername(loginReqProxy.getEmail());
            String s = jwtUtil.generateToken(userDetails);

            loginResponse.setEmail(loginReqProxy.getEmail());
            loginResponse.setJwtToken(s);
            return loginResponse;
        }
        return loginResponse;
    }

    @Override
    public String forgotPass(String email) {
        Optional<Users> byEmail = usersRepo.findByEmail(email);

        if(byEmail.isEmpty())
            throw  new UsernameNotFoundException("User not exist");

        otp = generateOtp();

        return "OTP Issued successfully: "+otp;
    }

    @Override
    public String verifyOtp(VerifyOtpReq verifyOtpReq) {
        if(verifyOtpReq.getEmail()==null || verifyOtpReq.getOtp()==null)
            return "Entere valid OTP and Email";

        Users users = usersRepo.findByEmail(verifyOtpReq.getEmail()).get();

        if(otp.equals(verifyOtpReq.getOtp()))
        {
            String encode = passwordEncoder.encode(verifyOtpReq.getPassword());
            users.setPassword(encode);
            usersRepo.save(users);
            return "Password updated successfully";
        }

        return "Password updation fail . Enter valid otp";
    }


    @Override
    public Boolean validateToken(String token) {


        String s = jwtUtil.extractUsername(token);
        Optional<Users> byEmail = usersRepo.findByEmail(s);

        if(byEmail.isEmpty())
            return false;

        Users users = byEmail.get();

        Set<GrantedAuthority> authorities = Arrays.stream(users.getRoles().split(","))
                .map(String::trim) // optional: remove whitespace
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());

        UserDetails userDetails = User.builder()
                .username(users.getEmail())
                .password(users.getPassword())
                .authorities(authorities)
                .build();

        if(jwtUtil.validateToken(token, userDetails))
        {
            return true;
        }
        else
            return false;
    }
}
