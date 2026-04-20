package com.neel.opl.auth_service.myexceptions;

import com.neel.opl.auth_service.entity.ApprovalStatus;
import lombok.Getter;

/**
 * Thrown when a user attempts to log in but their account
 * is either PENDING or REJECTED.
 */
@Getter
public class AccountNotApprovedException extends RuntimeException {

    private final ApprovalStatus status;

    public AccountNotApprovedException(ApprovalStatus status) {
        super(buildMessage(status));
        this.status = status;
    }

    private static String buildMessage(ApprovalStatus status) {
        return switch (status) {
            case PENDING  -> "Your account is pending approval by admin.";
            case REJECTED -> "Your account has been rejected by admin.";
            default       -> "Your account is not authorized to log in.";
        };
    }
}
