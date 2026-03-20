package com.neel.opl.hospital_service.service;

import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;

import java.util.List;

public interface HospitalService {

    String addHospital(HospitalReqProxy hospitalProxy);

    List<HospitalResponseProxy> getAllHospital();

    HospitalResponseProxy getHospitalById(Long id);

    String updateHospital(HospitalReqProxy hospitalProxy);
}