package com.neel.opl.hospital_service.controller;


import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import com.neel.opl.hospital_service.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // Add Hospital
    @PostMapping("/add")
    public String addHospital(@RequestBody HospitalReqProxy hospitalProxy) {
        return hospitalService.addHospital(hospitalProxy);
    }

    // Get All Hospitals
    @GetMapping("/all")
    public List<HospitalResponseProxy> getAllHospital() {
        return hospitalService.getAllHospital();
    }

    @GetMapping("/{id}")
    public HospitalResponseProxy getHospitalById(@PathVariable Long id) {
        return hospitalService.getHospitalById(id);
    }


    @PutMapping("/update")
    public String updateHospital(@RequestBody HospitalReqProxy hospitalProxy) {
        return hospitalService.updateHospital(hospitalProxy);
    }
}
