package com.neel.opl.hospital_service.proxy;


import com.neel.opl.hospital_service.entity.BloodReqStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodRequestResponseProxy {

    private Long id;
    private String blood_group;
    private Double blood_qty;
    private LocalDate required_date;
    private BloodReqStatus status;
    private Long hospital;
    private String hosptial_name;
}
