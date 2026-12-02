package com.banking.notificationservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ServiceInfoController {

    @GetMapping("/api/notification/info")
    public Map<String, String> info() {
        return Map.of(
            "service", "notification-service",
            "description", "Kafka event consumer and notification processing",
            "status", "UP"
        );
    }
}
