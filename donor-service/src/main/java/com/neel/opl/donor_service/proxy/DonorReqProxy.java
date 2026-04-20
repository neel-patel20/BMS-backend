package com.neel.opl.donor_service.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DonorReqProxy {
    private Long id;
    private String name;
    private Long userId;
    private String email;
    private String bloodGroup;
    private Double weight;
    private Double height;
    private String address;
}
