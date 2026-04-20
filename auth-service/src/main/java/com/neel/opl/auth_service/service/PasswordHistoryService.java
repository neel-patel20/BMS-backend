package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.entity.PasswordHistory;
import com.neel.opl.auth_service.repository.PasswordHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class   PasswordHistoryService {

    private static final int MAX_HISTORY = 3;

    @Autowired
    private PasswordHistoryRepo passwordHistoryRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Checks whether the given plain-text password matches any of the
     * user's last 3 stored (hashed) passwords.
     *
     * @return true if the password was recently used
     */
    public boolean isPasswordReused(Long userId, String plainPassword) {
        List<PasswordHistory> last3 = passwordHistoryRepo.findTop3ByUserIdOrderByCreatedAtDesc(userId);

        return last3.stream()
                .anyMatch(history -> passwordEncoder.matches(plainPassword, history.getHashedPassword()));
    }

    /**
     * Saves the new hashed password to history.
     * If the user already has 3 or more entries, the oldest one is deleted first
     * to keep the history capped at MAX_HISTORY.
     */
    public void saveToHistory(Long userId, String hashedPassword) {
        List<PasswordHistory> allHistory = passwordHistoryRepo.findByUserIdOrderByCreatedAtAsc(userId);

        // Trim oldest entries if at or above the limit
        while (allHistory.size() >= MAX_HISTORY) {
            passwordHistoryRepo.delete(allHistory.get(0));
            allHistory.remove(0);
        }

        passwordHistoryRepo.save(new PasswordHistory(userId, hashedPassword));
    }
}
