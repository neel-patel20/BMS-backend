package com.neel.opl.admin_service.proxy;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodStockReqProxy {
    private Long id;
    private String bloodGroup;  // e.g., A+, B-, O+
    @Min(value = 0,message = "Units can't be less than 0")
    private Integer unitsAvailable;
}
