package com.neel.opl.hospital_service.service.implementation;

import com.neel.opl.hospital_service.entity.Hospital;
import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import com.neel.opl.hospital_service.repository.HospitalRepo;
import com.neel.opl.hospital_service.service.HospitalService;
import com.neel.opl.hospital_service.utility.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalRepo hospitalRepo;

    @Autowired
    private MapperUtils mapperUtils;

    @Override
    public String addHospital(HospitalReqProxy hospitalProxy) {
        Hospital hospital = mapperUtils.getHospitalEntity(hospitalProxy);
        hospitalRepo.save(hospital);
        return "Hospital added successfully";
    }

    @Override
    public List<HospitalResponseProxy> getAllHospital() {
        List<Hospital> hospitals = hospitalRepo.findAll();
        return hospitals.stream()
                .map(mapperUtils::getHospitalResponse)
                .collect(Collectors.toList());
    }

    @Override
    public HospitalResponseProxy getHospitalById(Long id) {
        Optional<Hospital> hospitalOptional = hospitalRepo.findById(id);
        if (hospitalOptional.isEmpty()) {
            return null; // or throw exception
        }
        return mapperUtils.getHospitalResponse(hospitalOptional.get());
    }

    @Override
    public String updateHospital(HospitalReqProxy hospitalProxy) {
        Optional<Hospital> hospitalOptional = hospitalRepo.findById(hospitalProxy.getId());
        if (hospitalOptional.isEmpty()) {
            return "Hospital not found";
        }

        Hospital hospital = hospitalOptional.get();

        if (hospitalProxy.getHospitalName() != null)
            hospital.setHospitalName(hospitalProxy.getHospitalName());

        if (hospitalProxy.getEmail() != null)
            hospital.setEmail(hospitalProxy.getEmail());

        if (hospitalProxy.getPhone() != null)
            hospital.setPhone(hospitalProxy.getPhone());

        if (hospitalProxy.getLicenseNumber() != null)
            hospital.setLicenseNumber(hospitalProxy.getLicenseNumber());

        if (hospitalProxy.getAddress() != null)
            hospital.setAddress(hospitalProxy.getAddress());

        hospitalRepo.save(hospital);

        return "Hospital updated successfully";
    }
}
