package com.neel.opl.hospital_service.proxy;

import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodRequestReqProxy {

    private Long id;
    private String blood_group;
    private Double blood_qty;
    @Future(message = "Required data should be future date")
    private LocalDate required_date;
    private HospitalReqProxy hospital;
}
