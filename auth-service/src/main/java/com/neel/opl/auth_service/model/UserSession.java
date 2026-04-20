package com.neel.opl.auth_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Stored in Redis keyed by sessionId (UUID).
 * Contains everything needed to reconstruct authentication on each request.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSession implements Serializable {
    private String email;
    private String jwt;
}
