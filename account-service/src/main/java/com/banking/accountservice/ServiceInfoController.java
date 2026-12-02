package com.banking.accountservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ServiceInfoController {

    @GetMapping("/api/account/info")
    public Map<String, String> info() {
        return Map.of(
            "service", "account-service",
            "description", "Bank account creation and balance management",
            "status", "UP"
        );
    }
}
