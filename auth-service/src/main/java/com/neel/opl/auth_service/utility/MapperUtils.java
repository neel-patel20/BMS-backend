package com.neel.opl.auth_service.utility;


import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.proxy.SignUpReqProxy;
import com.neel.opl.auth_service.proxy.SignUpResponseProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MapperUtils {


    @Autowired
    private ObjectMapper objectMapper;

    public Users getUsersEntity(SignUpReqProxy usersReqProxy) {
        Users user = new Users();
        user.setEmail(usersReqProxy.getEmail());
        user.setPassword(usersReqProxy.getPassword());
        user.setRoles(usersReqProxy.getRoles());
        // failedAttempts defaults to 0, approvalStatus set by @PrePersist
        return user;
    }

    public SignUpResponseProxy getUserResponse (Users users)
    {
        SignUpResponseProxy signUpResponseProxy = new SignUpResponseProxy();

        signUpResponseProxy.setId(users.getId());
        signUpResponseProxy.setEmail(users.getEmail());
        signUpResponseProxy.setRoles(users.getRoles());

        return signUpResponseProxy;

    }





}
