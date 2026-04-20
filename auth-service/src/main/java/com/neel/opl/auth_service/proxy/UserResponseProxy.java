package com.neel.opl.auth_service.proxy;

import com.neel.opl.auth_service.entity.ApprovalStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseProxy {

    private Long id;
    private String email;
    private String roles;
    private ApprovalStatus approvalStatus;
}
