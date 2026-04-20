package com.neel.opl.hospital_service.service;

import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import com.neel.opl.hospital_service.proxy.PageResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface HospitalService {

    String addHospital(HospitalReqProxy hospitalProxy);

    PageResponse<HospitalResponseProxy> getAllHospital(int page, int size);

    HospitalResponseProxy getHospitalById(Long id);

    String updateHospital(HospitalReqProxy hospitalProxy);

    String deleteHospitel(Long id);

    HospitalResponseProxy getHospitalByEmail(String email);

}