package com.elamaran.api_rate_limiter.controller;

import com.elamaran.api_rate_limiter.service.RateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public ResponseEntity<String> testApi(
            HttpServletRequest request,
            @RequestHeader(value = "X-ROLE", defaultValue = "FREE") String role
    ) {

        String ip = request.getRemoteAddr();
        String key = ip + ":" + role;

        if (!RateLimiter.allowRequest(key, role)) {
            return ResponseEntity
                    .status(429)
                    .body("Rate limit exceeded for role: " + role);
        }

        return ResponseEntity.ok("API is working for role: " + role);
    }
}
