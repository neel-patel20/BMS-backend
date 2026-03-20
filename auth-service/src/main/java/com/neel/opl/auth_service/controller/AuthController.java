package com.neel.opl.auth_service.controller;


import com.neel.opl.auth_service.proxy.*;
import com.neel.opl.auth_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService usersService;


   @PostMapping("/login")
   public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginReqProxy loginReqProxy)
   {
       return ResponseEntity.ok( usersService.login(loginReqProxy));
   }

    @PostMapping("/signup")
    public ResponseEntity<String> addUser(@Valid @RequestBody SignUpReqProxy usersReqProxy)
    {
        return  ResponseEntity.ok(usersService.signUp(usersReqProxy));
    }

    @GetMapping("/forgot-password/{email}")
    public ResponseEntity<String> forgotpass(@PathVariable String email)
    {
        return ResponseEntity.ok(usersService.forgotPass(email));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody VerifyOtpReq verifyOtpReq)
    {
        return ResponseEntity.ok(usersService.verifyOtp(verifyOtpReq));
    }

    @PostMapping("/validate-token")
    public ResponseEntity<Boolean> validateTokebn( @RequestHeader("Authorization") String token)
    {
        String actualToken = token.split("Bearer ")[1];
        return ResponseEntity.ok(usersService.validateToken(actualToken));
    }


}
