package com.neel.opl.hospital_service.controller;


import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;
import com.neel.opl.hospital_service.service.BloodRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/request")
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    @PostMapping("/add-request")
    public ResponseEntity<String> addBloodRequest(@Valid @RequestBody BloodRequestReqProxy bloodRequestReqProxy)
    {
        return ResponseEntity.ok(bloodRequestService.addBloodRequest(bloodRequestReqProxy));
    }

    @GetMapping("/get-all-request")
    public ResponseEntity<List<BloodRequestResponseProxy>> getAllRequest()
    {
        return ResponseEntity.ok(bloodRequestService.getAllBloodRequest());
    }

    @GetMapping("/get-by-hospital/{id}")
    public ResponseEntity<List<BloodRequestResponseProxy>> getRequestByHospital(@PathVariable Long id)
    {
        return ResponseEntity.ok(bloodRequestService.getByHospital(id));
    }
}
