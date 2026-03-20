package com.neel.opl.auth_service.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpResponseProxy {
    private Long id;
    private String email;
    private String roles;
}
