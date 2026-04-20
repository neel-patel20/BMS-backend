package com.neel.opl.auth_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Stores the last N hashed passwords for a user.
 * Used to prevent password reuse during reset.
 */
@Entity
@Data
@NoArgsConstructor
public class PasswordHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to the user — no FK constraint needed, just the user's id
    @Column(nullable = false)
    private Long userId;

    // BCrypt hashed password
    @Column(nullable = false)
    private String hashedPassword;

    // When this password was set — used to determine oldest entry to delete
    @Column(nullable = false)
    private LocalDateTime createdAt;

    public PasswordHistory(Long userId, String hashedPassword) {
        this.userId = userId;
        this.hashedPassword = hashedPassword;
        this.createdAt = LocalDateTime.now();
    }
}
