package com.banking.paymentservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ServiceInfoController {

    @GetMapping("/api/payment/info")
    public Map<String, String> info() {
        return Map.of(
            "service", "payment-service",
            "description", "Payment orchestration",
            "status", "UP"
        );
    }
}
