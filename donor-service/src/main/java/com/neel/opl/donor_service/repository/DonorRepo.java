package com.neel.opl.donor_service.repository;

import com.neel.opl.donor_service.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DonorRepo extends JpaRepository<Donor,Long> {

    Optional<Donor> findByUserId(Long id);

    Optional<Donor> findByEmail(String email);
}
