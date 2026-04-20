package com.neel.opl.admin_service.controller;

import com.neel.opl.admin_service.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RefreshScope
@RequestMapping("admin/admin-approve")
public class AdminController {

    @Autowired
    private ApprovalService approvalService;

    @PostMapping("/approve/donor/{id}")
    public ResponseEntity<String> approveDonor(@PathVariable Long id) {

        System.out.println("Inside approveDonor controller");
        String s = approvalService.donorApprove(id);
        System.out.println("Message: "+s);
        return ResponseEntity.ok(s);
    }

    @PostMapping("/approve/hospital/{id}")
    public ResponseEntity<String> approveHospital(@PathVariable Long id) {

        System.out.println("Inside approveHospital controller");
        String s = approvalService.hospitalApprove(id);
        System.out.println("Message: "+s);
        return ResponseEntity.ok(s);
    }



}
