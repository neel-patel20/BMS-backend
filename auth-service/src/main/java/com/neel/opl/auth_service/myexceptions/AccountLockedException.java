package com.neel.opl.auth_service.myexceptions;

import lombok.Getter;

/**
 * Thrown when a user attempts to log in but their account is temporarily locked
 * due to too many consecutive failed login attempts.
 */
@Getter
public class AccountLockedException extends RuntimeException {

    private final long remainingMinutes;
    private final long remainingSeconds;

    public AccountLockedException(long remainingMinutes, long remainingSeconds) {
        super("Account is locked");
        this.remainingMinutes = remainingMinutes;
        this.remainingSeconds = remainingSeconds;
    }
}
