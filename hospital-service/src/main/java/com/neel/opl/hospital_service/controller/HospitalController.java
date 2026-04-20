package com.neel.opl.hospital_service.controller;


import com.neel.opl.hospital_service.proxy.HospitalReqProxy;
import com.neel.opl.hospital_service.proxy.HospitalResponseProxy;
import com.neel.opl.hospital_service.proxy.PageResponse;
import com.neel.opl.hospital_service.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:4200")
@RefreshScope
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
    public PageResponse<HospitalResponseProxy> getAllHospital(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return hospitalService.getAllHospital(page, size);
    }

    @GetMapping("/{id}")
    public HospitalResponseProxy getHospitalById(@PathVariable Long id) {
        return hospitalService.getHospitalById(id);
    }


    @GetMapping("getBy-email/{email}")
    public HospitalResponseProxy getHospitalByEmail(@PathVariable String email) {
        return hospitalService.getHospitalByEmail(email);
    }

    @PutMapping("/update")
    public String updateHospital(@RequestBody HospitalReqProxy hospitalProxy) {
        return hospitalService.updateHospital(hospitalProxy);
    }

    @GetMapping("/delete/{id}")
    public String deleteHospital(@PathVariable Long id)
    {
        return hospitalService.deleteHospitel(id);
    }
}
