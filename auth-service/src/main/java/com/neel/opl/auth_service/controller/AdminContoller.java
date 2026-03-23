package com.neel.opl.auth_service.controller;

import com.neel.opl.auth_service.service.ApprovalService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth-admin")
public class AdminContoller {

    @Autowired
    private ApprovalService approvalService;

    @PostMapping("/donor/approve/{id}")
    public ResponseEntity<String> approveDonor(@PathVariable Long id, HttpServletRequest httpServletRequest) {


        return ResponseEntity.ok(approvalService.donorApprove(id));
    }

    @PostMapping("/hospital/approve/{id}")
    public ResponseEntity<String> approveHospital(@PathVariable Long id, HttpServletRequest httpServletRequest) {


        return ResponseEntity.ok(approvalService.hospitalApprove(id));
    }
}
