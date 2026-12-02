package com.banking.transactionservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ServiceInfoController {

    @GetMapping("/api/transaction/info")
    public Map<String, String> info() {
        return Map.of(
            "service", "transaction-service",
            "description", "Deposits, withdrawals and transfers",
            "status", "UP"
        );
    }
}
