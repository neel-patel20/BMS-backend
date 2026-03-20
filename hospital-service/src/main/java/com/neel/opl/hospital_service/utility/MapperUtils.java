package com.neel.opl.hospital_service.utility;

import com.neel.opl.hospital_service.entity.BloodRequest;
import com.neel.opl.hospital_service.entity.Hospital;
import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;
import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MapperUtils {

    @Autowired
    private ObjectMapper objectmapper;

    public Hospital getHospitalEntity(HospitalReqProxy proxy) {
       return objectmapper.convertValue(proxy, Hospital.class);
    }

    public HospitalResponseProxy getHospitalResponse(Hospital hospital)
    {

        HospitalResponseProxy response = new HospitalResponseProxy();

        response.setId(hospital.getId());
        response.setName(hospital.getHospitalName());
        response.setAddress(hospital.getAddress());
        response.setContact(hospital.getPhone());


        if (hospital.getBloodRequests() != null) {
            response.setBloodRequests(
                    hospital.getBloodRequests()
                            .stream()
                            .map(BloodRequest::getId)
                            .toList()
            );
        }
        return response;

    }

    public BloodRequest getBloodReqEntity(BloodRequestReqProxy bloodRequestReqProxy)
    {
        return   objectmapper.convertValue(bloodRequestReqProxy, BloodRequest.class);
    }

    public BloodRequestResponseProxy getBloodReqResponseProxy(BloodRequest bloodRequest)
    {
        BloodRequestResponseProxy bloodRequestResponseProxy = new BloodRequestResponseProxy();

        bloodRequestResponseProxy.setId(bloodRequest.getId());
        bloodRequestResponseProxy.setBlood_group(bloodRequest.getBlood_group());
        bloodRequestResponseProxy.setBlood_qty(bloodRequest.getBlood_qty());

        bloodRequestResponseProxy.setRequired_date(bloodRequest.getRequired_date());
        bloodRequestResponseProxy.setStatus(bloodRequest.getStatus());


        if(bloodRequest.getHospital()!=null)
        {
            bloodRequestResponseProxy.setHospital(bloodRequest.getHospital().getId());
            bloodRequestResponseProxy.setHosptial_name(bloodRequest.getHospital().getHospitalName());
        }
        return  bloodRequestResponseProxy;
    }

}