package com.neel.opl.auth_service.controller;

import com.neel.opl.auth_service.proxy.UserResponseProxy;
import com.neel.opl.auth_service.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@RefreshScope
public class AdminContoller {

    @Autowired
    private ApprovalService approvalService;

    // ── Donor ──────────────────────────────────────────────────────────────

    @PostMapping("/donor/approve/{id}")
    public ResponseEntity<String> approveDonor(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.donorApprove(id));
    }

    @PostMapping("/donor/reject/{id}")
    public ResponseEntity<String> rejectDonor(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.donorReject(id));
    }

    @GetMapping("/donor/pending")
    public ResponseEntity<List<UserResponseProxy>> getPendingDonors() {
        return ResponseEntity.ok(approvalService.getAllPendingDonor());
    }

    // ── Hospital ───────────────────────────────────────────────────────────

    @PostMapping("/hospital/approve/{id}")
    public ResponseEntity<String> approveHospital(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.hospitalApprove(id));
    }

    @PostMapping("/hospital/reject/{id}")
    public ResponseEntity<String> rejectHospital(@PathVariable Long id) {
        return ResponseEntity.ok(approvalService.hospitalReject(id));
    }

    @GetMapping("/hospital/pending")
    public ResponseEntity<List<UserResponseProxy>> getPendingHospitals() {
        return ResponseEntity.ok(approvalService.getAllPendingHospital());
    }
}
