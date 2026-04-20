package com.neel.opl.admin_service.controller;

import com.neel.opl.admin_service.proxy.BloodStockReqProxy;
import com.neel.opl.admin_service.proxy.BloodStockResProxy;
import com.neel.opl.admin_service.proxy.DeductStockReqProxy;
import com.neel.opl.admin_service.service.BloodStockService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/admin/blood-stock")
public class BloodStockController {

    // Injection of RestTemplate into class

    @Autowired
    private RestTemplate template;

    @Autowired
    private BloodStockService bloodStockService;

    // Add Blood Stock
    @PostMapping("/add")
    public String addBloodStock(@Valid @RequestBody BloodStockReqProxy proxy) {

        return bloodStockService.addBloodStock(proxy);
    }

    // Get All Blood Stock
    @GetMapping("/all")
    public List<BloodStockResProxy> getAllBloodStock(HttpServletRequest request) {
        return bloodStockService.getAllBloodStock();
    }

    // Get Blood Stock by Id
    @GetMapping("/{id}")
    public BloodStockResProxy getBloodStockById(@PathVariable Long id) {
        return bloodStockService.getBloodStockById(id);
    }


    @PutMapping("/update")
    public String updateBloodStock(@RequestBody BloodStockReqProxy proxy) {
        return bloodStockService.updateBloodStock(proxy);
    }

    // Called internally by hospital-service when a blood request is approved
    @PutMapping("/deduct")
    public ResponseEntity<String> deductBloodStock(@RequestBody DeductStockReqProxy req) {
        return ResponseEntity.ok(bloodStockService.deductBloodStock(req.getBloodGroup(), req.getUnits()));
    }

    @GetMapping("/validate-token")
    public ResponseEntity<String> checkToken(HttpServletRequest request) {

        String authorization = request.getHeader("Authorization");

        String URL = "http://localhost:8081/auth/validate-token";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authorization);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Boolean> response = template.exchange(
                URL,
                HttpMethod.POST,
                entity,
                Boolean.class
        );

        boolean isValid = Boolean.TRUE.equals(response.getBody());

        if (isValid) {
            return ResponseEntity.ok("Valid Token");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Token");
        }
    }
}