package com.neel.opl.auth_service.repository;

import com.neel.opl.auth_service.entity.ApprovalStatus;
import com.neel.opl.auth_service.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsersRepo extends JpaRepository<Users, Long> {

    Optional<Users> findByEmail(String email);

    // Fetch all users with PENDING status for a given role
    List<Users> findByApprovalStatusAndRoles(ApprovalStatus status, String roles);
}
