package com.meesho.sms_sender.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.meesho.sms_sender.model.SmsEvent;
import com.meesho.sms_sender.model.SmsRequest;

@Service
public class SmsService {
    private final KafkaTemplate<String, SmsEvent> kafkaTemplate;
    private final StringRedisTemplate redisTemplate;
    private static final String TOPIC = "sms-events";

    public SmsService(KafkaTemplate<String, SmsEvent> kafkaTemplate, StringRedisTemplate redisTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.redisTemplate = redisTemplate;
    }

    public String sendSms(SmsRequest request) {
        String phoneNumber = request.getPhoneNumber();
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be empty");
        }

        Boolean isBlocked = redisTemplate.hasKey("blocked_user:" + phoneNumber);
        if (Boolean.TRUE.equals(isBlocked)) {
            throw new RuntimeException("SMS blocked: Number is in the blocklist");
        }

        
        String status = Math.random() > 0.1 ? "SUCCESS" : "FAIL";

        SmsEvent event = new SmsEvent(request, status);

        kafkaTemplate.send(TOPIC, phoneNumber, event);

        return status;
    }
}