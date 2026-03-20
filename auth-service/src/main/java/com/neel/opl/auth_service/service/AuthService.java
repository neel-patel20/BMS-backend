package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.proxy.*;
import org.jspecify.annotations.Nullable;

public interface AuthService {
    public String signUp(SignUpReqProxy usersReqProxy);

    public LoginResponse login(LoginReqProxy loginReqProxy);

    public String forgotPass(String email);
    public String verifyOtp(VerifyOtpReq verifyOtpReq);

     Boolean validateToken(String jwttoken);
}
