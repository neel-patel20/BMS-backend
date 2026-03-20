package com.neel.opl.hospital_service.repository;

import com.neel.opl.hospital_service.entity.Hospital;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepo extends JpaRepository<Hospital,Long> {
}
