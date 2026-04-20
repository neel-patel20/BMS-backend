package com.neel.opl.auth_service.repository;

import com.neel.opl.auth_service.entity.PasswordHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PasswordHistoryRepo extends JpaRepository<PasswordHistory, Long> {

    // Returns last N passwords ordered newest first
    List<PasswordHistory> findTop3ByUserIdOrderByCreatedAtDesc(Long userId);

    // Returns ALL history for a user ordered oldest first — used for trimming
    List<PasswordHistory> findByUserIdOrderByCreatedAtAsc(Long userId);
}
