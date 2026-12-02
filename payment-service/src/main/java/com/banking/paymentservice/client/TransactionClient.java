package com.banking.paymentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "transaction-service", url = "${clients.transaction-service.url}")
public interface TransactionClient {
    @GetMapping("/api/transactions/{id}")
    Map<String, Object> getTransaction(@PathVariable("id") Long id);
}
