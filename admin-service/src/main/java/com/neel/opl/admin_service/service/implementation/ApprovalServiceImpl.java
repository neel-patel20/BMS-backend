package com.neel.opl.admin_service.service.implementation;

import com.neel.opl.admin_service.service.ApprovalService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public String donorApprove(Long id) {

        HttpServletRequest request =
                ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();

        String token = request.getHeader("Authorization");

        System.out.println("Token with bearer "+token);
        String URL= "http://localhost:8081/auth-admin";
        String url = URL+ "/donor/approve/" + id;
        System.out.println("final url:"+url);
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        restTemplate.exchange(url, HttpMethod.POST, entity, Void.class);

        return "Donor Approved";
    }

    @Override
    public String hospitalApprove(Long id) {
        HttpServletRequest request =
                ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();

        String token = request.getHeader("Authorization");

        System.out.println("Token with bearer "+token);
        String URL= "http://localhost:8081/auth-admin";
        String url = URL+ "/hospital/approve/" + id;
        System.out.println("final url:"+url);
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        restTemplate.exchange(url, HttpMethod.POST, entity, Void.class);

        return "Hospital Approved by admin";
    }
}
