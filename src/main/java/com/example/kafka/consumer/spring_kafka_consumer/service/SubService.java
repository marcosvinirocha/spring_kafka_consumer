package com.example.kafka.consumer.spring_kafka_consumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SubService {
    
    @KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-group-id")
    public void consume(String message) {
        System.out.println("SubService received message: " + message);
    }

}
