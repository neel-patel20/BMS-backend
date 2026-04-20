package com.neel.opl.admin_service.service;

import com.neel.opl.admin_service.proxy.BloodStockReqProxy;
import com.neel.opl.admin_service.proxy.BloodStockResProxy;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface BloodStockService {
    String addBloodStock(BloodStockReqProxy proxy);

    List<BloodStockResProxy> getAllBloodStock();

    BloodStockResProxy getBloodStockById(Long id);

    String updateBloodStock(BloodStockReqProxy proxy);

    String deductBloodStock(String bloodGroup, Double units);


}
