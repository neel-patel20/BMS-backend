package com.neel.opl.hospital_service.service.implementation;


import com.neel.opl.hospital_service.entity.BloodReqStatus;
import com.neel.opl.hospital_service.entity.BloodRequest;
import com.neel.opl.hospital_service.myexceptions.NotFoundException;
import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;
import com.neel.opl.hospital_service.repository.BloodRequestRepo;
import com.neel.opl.hospital_service.service.BloodRequestService;
import com.neel.opl.hospital_service.utility.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BloodReqServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepo bloodRequestRepo;

    @Autowired
    private MapperUtils mapperUtils;

    @Override
    public String addBloodRequest(BloodRequestReqProxy bloodRequestReqProxy) {

        BloodRequest bloodReqEntity = mapperUtils.getBloodReqEntity(bloodRequestReqProxy);
        bloodReqEntity.setStatus(BloodReqStatus.PENDING);
        bloodReqEntity.setLocalDateTime(LocalDateTime.now());
        bloodRequestRepo.save(bloodReqEntity);
        return "Blood request done successfully";
    }

    @Override
    public List<BloodRequestResponseProxy> getAllBloodRequest() {

        List<BloodRequest> all = bloodRequestRepo.findAll();
       return all.stream().map(r-> mapperUtils.getBloodReqResponseProxy(r)).toList();
    }

    @Override
    public List<BloodRequestResponseProxy> getByHospital(Long id) {
        List<BloodRequest> allByHospitalId = bloodRequestRepo.findAllByHospitalId(id);

       return allByHospitalId.stream().map(r->mapperUtils.getBloodReqResponseProxy(r)).toList();

    }

}
