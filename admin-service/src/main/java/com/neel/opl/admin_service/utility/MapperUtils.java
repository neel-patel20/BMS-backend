package com.neel.opl.admin_service.utility;

import com.neel.opl.admin_service.entity.BloodStock;
import com.neel.opl.admin_service.proxy.BloodStockReqProxy;
import com.neel.opl.admin_service.proxy.BloodStockResProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MapperUtils {

    @Autowired
    private ObjectMapper objectMapper;

    public BloodStock getEntity(BloodStockReqProxy proxy) {

        return objectMapper.convertValue(proxy, BloodStock.class);
    }

    public BloodStockReqProxy getProxy(BloodStock stock) {

        return objectMapper.convertValue(stock, BloodStockReqProxy.class);
    }

    public BloodStockResProxy getStockResponseProxy(BloodStock stock)
    {
         BloodStockResProxy bloodStockResProxy = new BloodStockResProxy();

         bloodStockResProxy.setId(stock.getId());
         bloodStockResProxy.setBloodGroup(stock.getBloodGroup());
         bloodStockResProxy.setUnitsAvailable(stock.getUnitsAvailable());
         bloodStockResProxy.setCreatedAt(stock.getCreatedAt());
         bloodStockResProxy.setUpdatedAt(stock.getUpdatedAt());
         return bloodStockResProxy;
    }
}
