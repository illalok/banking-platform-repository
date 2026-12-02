package com.banking.notificationservice.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BankingEventListener {

    @KafkaListener(topics = {"user-created", "payment-completed"}, groupId = "notification-service")
    public void onEvent(String event) {
        System.out.println("Notification Service received event: " + event);
    }
}
