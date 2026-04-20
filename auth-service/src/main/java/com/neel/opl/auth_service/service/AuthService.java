package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.proxy.*;

public interface AuthService {
    Long signUp(SignUpReqProxy usersReqProxy);

    LoginResponse login(LoginReqProxy loginReqProxy);

    String forgotPassword(String email);

    String resetPassword(ResetPasswordReq resetPasswordReq);

    Boolean validateToken(String jwttoken);
}
