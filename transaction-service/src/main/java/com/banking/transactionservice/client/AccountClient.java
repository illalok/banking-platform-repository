package com.banking.transactionservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "account-service", url = "${clients.account-service.url}")
public interface AccountClient {
    @GetMapping("/api/accounts/{id}")
    Map<String, Object> getAccount(@PathVariable("id") Long id);
}
