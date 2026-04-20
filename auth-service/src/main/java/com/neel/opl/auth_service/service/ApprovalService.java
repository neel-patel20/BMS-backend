package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.proxy.UserResponseProxy;

import java.util.List;

public interface ApprovalService {

    String donorApprove(Long id);
    String donorReject(Long id);

    String hospitalApprove(Long id);
    String hospitalReject(Long id);

    List<UserResponseProxy> getAllPendingDonor();
    List<UserResponseProxy> getAllPendingHospital();
}
