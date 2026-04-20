package com.neel.opl.hospital_service.service;



import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;

import java.util.List;

public interface BloodRequestService {
        String addBloodRequest(BloodRequestReqProxy bloodRequestReqProxy);

        List<BloodRequestResponseProxy> getAllBloodRequest();

        List<BloodRequestResponseProxy> getByHospital(Long id);

        // Approve: checks stock in admin-service, deducts if available
        String approveRequest(Long requestId);

        // Reject: simply marks the request as REJECTED
        String rejectRequest(Long requestId);
}
