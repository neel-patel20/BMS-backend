package com.neel.opl.hospital_service.controller;


import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;
import com.neel.opl.hospital_service.service.BloodRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/request")
@RefreshScope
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

    // Approve a blood request — deducts from admin-service stock
    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approveRequest(@PathVariable Long id) {
        return ResponseEntity.ok(bloodRequestService.approveRequest(id));
    }

    // Reject a blood request — no stock change
    @PutMapping("/reject/{id}")
    public ResponseEntity<String> rejectRequest(@PathVariable Long id) {
        return ResponseEntity.ok(bloodRequestService.rejectRequest(id));
    }
}
