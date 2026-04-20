package com.neel.opl.donor_service.controller;

import com.neel.opl.donor_service.proxy.DonorReqProxy;
import com.neel.opl.donor_service.proxy.PageResponse;
import com.neel.opl.donor_service.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/donor")
@RefreshScope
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
    public PageResponse<DonorReqProxy> getAllDonor(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return donorService.getAllDonor(page, size);
    }

    // Get Donor By Id
    @GetMapping("get-byId/{id}")
    public DonorReqProxy getDonorById(@PathVariable Long id) {
        return donorService.getDonorById(id);
    }

    @GetMapping("get-byUserId/{id}")
    public DonorReqProxy getDonorByUserId(@PathVariable Long id) {
        return donorService.getDonorByUserId(id);
    }

    @GetMapping("get-byEmail/{email}")
    public DonorReqProxy getDonorByEmail(@PathVariable String email) {
        return donorService.getDonorByEmail(email);
    }
    // Update Donor
    @PutMapping("/update")
    public String updateDonor(@RequestBody DonorReqProxy donorReqProxy) {
        return donorService.updateDonor(donorReqProxy);
    }

    @GetMapping("/delete/{id}")
    public String deleteDonor(@PathVariable Long id)
    {
        return donorService.deleteDonor(id);
    }
}
