package com.neel.opl.hospital_service.repository;

import com.neel.opl.hospital_service.entity.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BloodRequestRepo extends JpaRepository<BloodRequest,Long> {

    @Query(value = "SELECT * FROM blood_request WHERE hospital_id = :id", nativeQuery = true)
    List<BloodRequest> findAllByHospitalId(@Param("id") Long id);

}
