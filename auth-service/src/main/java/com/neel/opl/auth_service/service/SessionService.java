package com.neel.opl.auth_service.service;

import com.neel.opl.auth_service.model.UserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class SessionService {

    private static final String SESSION_PREFIX = "session:";
    private static final long SESSION_TTL_MINUTES = 60;

    @Autowired
    private RedisTemplate<String, UserSession> sessionRedisTemplate;

    /** Store a new session in Redis with 60-minute TTL */
    public void save(String sessionId, UserSession session) {
        sessionRedisTemplate.opsForValue().set(
                SESSION_PREFIX + sessionId,
                session,
                SESSION_TTL_MINUTES,
                TimeUnit.MINUTES
        );
    }

    /** Retrieve session by sessionId — returns null if not found or expired */
    public UserSession get(String sessionId) {
        return sessionRedisTemplate.opsForValue().get(SESSION_PREFIX + sessionId);
    }

    /** Remove session on logout */
    public void delete(String sessionId) {
        sessionRedisTemplate.delete(SESSION_PREFIX + sessionId);
    }
}
