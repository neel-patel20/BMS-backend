package com.neel.opl.donor_service.controller;

import com.neel.opl.donor_service.proxy.DonorReqProxy;
import com.neel.opl.donor_service.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donor")
public class DonorController {

    @Autowired
    private DonorService donorService;


    // Add Donor
    @PostMapping("/add")
    public String addDonor(@RequestBody DonorReqProxy donorReqProxy) {
        return donorService.addDonor(donorReqProxy);
    }

    // Get All Donors
    @GetMapping("/all")
    public List<DonorReqProxy> getAllDonor() {
        return donorService.getAllDonor();
    }

    // Get Donor By Id
    @GetMapping("/{id}")
    public DonorReqProxy getDonorById(@PathVariable Long id) {
        return donorService.getDonorById(id);
    }

    // Update Donor
    @PutMapping("/update")
    public String updateDonor(@RequestBody DonorReqProxy donorReqProxy) {
        return donorService.updateDonor(donorReqProxy);
    }
}
