package com.neel.opl.admin_service.service.implementation;

import com.neel.opl.admin_service.entity.BloodStock;
import com.neel.opl.admin_service.proxy.BloodStockReqProxy;
import com.neel.opl.admin_service.proxy.BloodStockResProxy;
import com.neel.opl.admin_service.repository.BloodStockRepo;
import com.neel.opl.admin_service.service.BloodStockService;
import com.neel.opl.admin_service.utility.MapperUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BloodStockServiceImpl implements BloodStockService {

    @Autowired
    private BloodStockRepo bloodStockRepo;

    @Autowired
    private MapperUtils mapper;

    @Override
    public String addBloodStock(BloodStockReqProxy proxy) {
        BloodStock stock = mapper.getEntity(proxy);
        bloodStockRepo.save(stock);
        return "Blood stock added successfully";
    }



    @Override
    public List<BloodStockResProxy> getAllBloodStock() {
        return bloodStockRepo.findAll()
                .stream()
                .map(mapper::getStockResponseProxy)
                .collect(Collectors.toList());
    }

    @Override
    public BloodStockResProxy getBloodStockById(Long id) {
        Optional<BloodStock> stockOptional = bloodStockRepo.findById(id);
        return stockOptional.map(mapper::getStockResponseProxy).orElse(null);
    }

    @Override
    public String updateBloodStock(BloodStockReqProxy proxy) {
        Optional<BloodStock> stockOptional = bloodStockRepo.findById(proxy.getId());
        if (stockOptional.isEmpty()) {
            return "Blood stock not found";
        }

        BloodStock stock = stockOptional.get();

        if (proxy.getBloodGroup() != null)
            stock.setBloodGroup(proxy.getBloodGroup());

        if (proxy.getUnitsAvailable() != null)
            stock.setUnitsAvailable(proxy.getUnitsAvailable());

        bloodStockRepo.save(stock);

        return "Blood stock updated successfully";
    }


}