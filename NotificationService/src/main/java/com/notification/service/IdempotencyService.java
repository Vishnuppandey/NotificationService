package com.notification.service;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class IdempotencyService {

    private final StringRedisTemplate redis;

    public IdempotencyService(
            StringRedisTemplate redis) {

        this.redis = redis;
    }

    public boolean acquire(
            String key) {

        Boolean result =
                redis.opsForValue()
                        .setIfAbsent(
                                key,
                                "processed",
                                Duration.ofMinutes(5));

        return Boolean.TRUE.equals(result);
    }
}