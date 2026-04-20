package com.neel.opl.auth_service.controller;

import com.neel.opl.auth_service.proxy.*;
import com.neel.opl.auth_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RefreshScope
public class AuthController {

    @Autowired
    private AuthService usersService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginReqProxy loginReqProxy) {
        return ResponseEntity.ok(usersService.login(loginReqProxy));
    }

    @PostMapping("/signup")
    public ResponseEntity<Long> addUser(@Valid @RequestBody SignUpReqProxy usersReqProxy) {
        return ResponseEntity.ok(usersService.signUp(usersReqProxy));
    }

    @GetMapping("/forgot-password/{email}")
    public ResponseEntity<String> forgotPassword(@PathVariable String email) {
        return ResponseEntity.ok(usersService.forgotPassword(email));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordReq resetPasswordReq) {
        return ResponseEntity.ok(usersService.resetPassword(resetPasswordReq));
    }

    @PostMapping("/validate-token")
    public ResponseEntity<Boolean> validateToken(@RequestHeader("Authorization") String token) {
        String actualToken = token.split("Bearer ")[1];
        return ResponseEntity.ok(usersService.validateToken(actualToken));
    }
}
