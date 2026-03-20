package com.neel.opl.admin_service.repository;

import com.neel.opl.admin_service.entity.BloodStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BloodStockRepo extends JpaRepository<BloodStock,Long> {
    BloodStock findByBloodGroup(String bloodGroup);
}
