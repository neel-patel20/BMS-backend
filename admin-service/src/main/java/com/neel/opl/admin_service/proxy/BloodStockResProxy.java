package com.neel.opl.admin_service.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodStockResProxy {

    private Long id;
    private String bloodGroup;  // e.g., A+, B-, O+
    private Integer unitsAvailable;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
