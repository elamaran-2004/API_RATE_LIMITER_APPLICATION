package com.elamaran.api_rate_limiter;

import com.elamaran.api_rate_limiter.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String role) {
        return JwtUtil.generateToken(role.toUpperCase());
    }
}
