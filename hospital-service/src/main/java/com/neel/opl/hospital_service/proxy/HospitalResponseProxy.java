package com.neel.opl.hospital_service.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HospitalResponseProxy {
    private Long id;
    private String name;
    private  String email;
    private String address;
    private String contact;
    private String licenseNumber;
//    private List<Long> bloodRequests;
}
