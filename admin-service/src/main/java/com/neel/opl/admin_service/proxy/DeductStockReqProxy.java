package com.neel.opl.admin_service.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeductStockReqProxy {
    private String bloodGroup;
    private Double units;
}
