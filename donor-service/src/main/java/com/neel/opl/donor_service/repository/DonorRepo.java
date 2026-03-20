package com.neel.opl.donor_service.repository;

import com.neel.opl.donor_service.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonorRepo extends JpaRepository<Donor,Long> {
}
