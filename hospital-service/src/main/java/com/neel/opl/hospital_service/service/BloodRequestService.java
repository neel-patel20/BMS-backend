package com.neel.opl.hospital_service.service;



import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;

import java.util.List;

public interface BloodRequestService {
        public String addBloodRequest(BloodRequestReqProxy bloodRequestReqProxy);

        public List<BloodRequestResponseProxy> getAllBloodRequest();

        public List<BloodRequestResponseProxy> getByHospital(Long id);
}
