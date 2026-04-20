package com.neel.opl.auth_service.entity;

/**
 * Represents the approval lifecycle of a user account.
 * - PENDING  : Newly registered, awaiting admin review (default)
 * - APPROVED : Admin has approved — user can log in
 * - REJECTED : Admin has rejected — user cannot log in
 */
public enum ApprovalStatus {
    PENDING,
    APPROVED,
    REJECTED
}
