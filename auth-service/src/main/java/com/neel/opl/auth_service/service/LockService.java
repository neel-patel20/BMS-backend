package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.myexceptions.AccountLockedException;
import com.neel.opl.auth_service.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class LockService {

    // Maximum number of consecutive failed attempts before locking the account
    public static final int MAX_FAILED_ATTEMPTS = 3;

    // How long the account stays locked (in hours)
    private static final int LOCK_DURATION_HOURS = 1;

    @Autowired
    private UsersRepo usersRepo;

    /**
     * Checks if the account is currently locked.
     * If the lock duration has passed, automatically unlocks the account.
     * If still locked, throws AccountLockedException with remaining time.
     */
    public void checkLockStatus(Users user) {
        if (user.getLockTime() == null) return; // not locked

        LocalDateTime unlockTime = user.getLockTime().plusHours(LOCK_DURATION_HOURS);

        if (LocalDateTime.now().isAfter(unlockTime)) {
            // Lock duration has expired — automatically unlock the account
            resetFailedAttempts(user);
        } else {
            // Still locked — calculate and report remaining time
            Duration remaining = Duration.between(LocalDateTime.now(), unlockTime);
            long minutes = remaining.toMinutes();
            long seconds = remaining.toSecondsPart();
            throw new AccountLockedException(minutes, seconds);
        }
    }

    /**
     * Called after a failed login attempt.
     * Increments the counter and locks the account if MAX_FAILED_ATTEMPTS is reached.
     */
    public void handleFailedAttempt(Users user) {
        int attempts = user.getFailedAttempts() + 1;
        user.setFailedAttempts(attempts);

        if (attempts >= MAX_FAILED_ATTEMPTS) {
            // Lock the account and record the lock time
            user.setLockTime(LocalDateTime.now());
        }

        usersRepo.save(user);
    }

    /**
     * Called after a successful login.
     * Resets failed attempts counter and clears any lock.
     */
    public void resetFailedAttempts(Users user) {
        user.setFailedAttempts(0);
        user.setLockTime(null);
        usersRepo.save(user);
    }
}
