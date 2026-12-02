package com.banking.userservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ServiceInfoController {

    @GetMapping("/api/user/info")
    public Map<String, String> info() {
        return Map.of(
            "service", "user-service",
            "description", "User registration and profile management",
            "status", "UP"
        );
    }
}
