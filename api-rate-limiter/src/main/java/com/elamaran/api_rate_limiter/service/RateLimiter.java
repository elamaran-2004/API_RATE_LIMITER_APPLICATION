package com.elamaran.api_rate_limiter.service;

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private static final long WINDOW_TIME = 60_000;

    private static final Map<String, Integer> requestCount = new HashMap<>();
    private static final Map<String, Long> windowStart = new HashMap<>();

    public static boolean allowRequest(String key, String role) {
        int limit = getLimitByRole(role);
        if (limit == Integer.MAX_VALUE) {
            return true; // ADMIN unlimited
        }

        long now = System.currentTimeMillis();

        windowStart.putIfAbsent(key, now);
        requestCount.putIfAbsent(key, 0);

        if (now - windowStart.get(key) > WINDOW_TIME) {
            windowStart.put(key, now);
            requestCount.put(key, 0);
        }

        if (requestCount.get(key) >= limit) {
            return false;
        }

        requestCount.put(key, requestCount.get(key) + 1);
        return true;
    }

    private static int getLimitByRole(String role) {
        return switch (role) {
            case "PREMIUM" -> 50;
            case "ADMIN" -> Integer.MAX_VALUE;
            default -> 5; // FREE
        };
    }
}

