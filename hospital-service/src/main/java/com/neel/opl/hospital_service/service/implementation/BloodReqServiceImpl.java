package com.neel.opl.hospital_service.service.implementation;

import com.neel.opl.hospital_service.entity.BloodReqStatus;
import com.neel.opl.hospital_service.entity.BloodRequest;
import com.neel.opl.hospital_service.myexceptions.NotFoundException;
import com.neel.opl.hospital_service.proxy.BloodRequestReqProxy;
import com.neel.opl.hospital_service.proxy.BloodRequestResponseProxy;
import com.neel.opl.hospital_service.repository.BloodRequestRepo;
import com.neel.opl.hospital_service.service.BloodRequestService;
import com.neel.opl.hospital_service.utility.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class BloodReqServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepo bloodRequestRepo;

    @Autowired
    private MapperUtils mapperUtils;

    @Autowired
    private RestTemplate restTemplate;

    // Admin-service base URL — resolved via Eureka or direct URL from config
    @Value("${admin.service.url:http://localhost:8084}")
    private String adminServiceUrl;

    @Override
    public String addBloodRequest(BloodRequestReqProxy bloodRequestReqProxy) {
        BloodRequest bloodReqEntity = mapperUtils.getBloodReqEntity(bloodRequestReqProxy);
        bloodReqEntity.setStatus(BloodReqStatus.PENDING);
        bloodReqEntity.setLocalDateTime(LocalDateTime.now());
        bloodRequestRepo.save(bloodReqEntity);
        return "Blood request done successfully";
    }

    @Override
    public List<BloodRequestResponseProxy> getAllBloodRequest() {
        return bloodRequestRepo.findAll()
                .stream()
                .map(mapperUtils::getBloodReqResponseProxy)
                .toList();
    }

    @Override
    public List<BloodRequestResponseProxy> getByHospital(Long id) {
        return bloodRequestRepo.findAllByHospitalId(id)
                .stream()
                .map(mapperUtils::getBloodReqResponseProxy)
                .toList();
    }

    @Override
    public String approveRequest(Long requestId) {
        // Step 1: Fetch the blood request
        BloodRequest request = bloodRequestRepo.findById(requestId)
                .orElseThrow(() -> new NotFoundException("Blood request not found with id: " + requestId, HttpStatus.NOT_FOUND));

        if (request.getStatus() != BloodReqStatus.PENDING) {
            return "Request is already " + request.getStatus().name().toLowerCase();
        }

        // Step 2: Call admin-service to deduct stock — sends bloodGroup + units as JSON body
        // Returns: "DEDUCTED", "INSUFFICIENT_STOCK", or "STOCK_NOT_FOUND"
        String deductUrl = adminServiceUrl + "/admin/blood-stock/deduct";

        Map<String, Object> body = new java.util.HashMap<>();
        body.put("bloodGroup", request.getBlood_group());
        body.put("units", request.getBlood_qty());

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(body);
        String result = restTemplate.exchange(deductUrl, HttpMethod.PUT, requestEntity, String.class).getBody();
        // Step 3: Handle admin-service response
        if ("STOCK_NOT_FOUND".equals(result)) {
            return "Blood stock for group " + request.getBlood_group() + " is not available in stock.";
        }

        if ("INSUFFICIENT_STOCK".equals(result)) {
            return "Insufficient stock for blood group " + request.getBlood_group()
                    + ". Requested: " + request.getBlood_qty() + " units.";
        }

        // Step 4: Stock deducted — mark request as APPROVED
        request.setStatus(BloodReqStatus.APPROVED);
        bloodRequestRepo.save(request);

        return "Blood request approved and stock updated successfully.";
    }

    @Override
    public String rejectRequest(Long requestId) {
        BloodRequest request = bloodRequestRepo.findById(requestId)
                .orElseThrow(() -> new NotFoundException("Blood request not found with id: " + requestId, HttpStatus.NOT_FOUND));

        if (request.getStatus() != BloodReqStatus.PENDING) {
            return "Request is already " + request.getStatus().name().toLowerCase();
        }

        request.setStatus(BloodReqStatus.REJECTED);
        bloodRequestRepo.save(request);

        return "Blood request rejected successfully.";
    }
}
