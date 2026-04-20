package com.neel.opl.hospital_service.service.implementation;

import com.neel.opl.hospital_service.entity.Hospital;
import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import com.neel.opl.hospital_service.proxy.PageResponse;
import com.neel.opl.hospital_service.repository.HospitalRepo;
import com.neel.opl.hospital_service.service.HospitalService;
import com.neel.opl.hospital_service.utility.MapperUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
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
    public PageResponse<HospitalResponseProxy> getAllHospital(int page, int size) {
        return PageResponse.from(
                hospitalRepo.findAll(PageRequest.of(page, size))
                            .map(mapperUtils::getHospitalResponse)
        );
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

    @Override
    public String deleteHospitel(Long id) {
        hospitalRepo.deleteById(id);
        return "Deleted Sucessfully";
    }

    @Override
    public HospitalResponseProxy getHospitalByEmail(String email) {
        Optional<Hospital> hospitalOptional = hospitalRepo.findByEmail(email);

        if (hospitalOptional.isEmpty()) {
            return null; // or throw exception
        }
        return mapperUtils.getHospitalResponse(hospitalOptional.get());
    }
}
