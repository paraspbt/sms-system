package com.meesho.sms_sender.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.meesho.sms_sender.model.SmsRequest;
import com.meesho.sms_sender.model.SmsResponse;
import com.meesho.sms_sender.service.SmsService;


@RestController
@RequestMapping("/v1/sms")
public class SmsController {

    private final SmsService smsService;

    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping("/send")
    public ResponseEntity<SmsResponse> sendSms(@RequestBody SmsRequest request) {
        String status = smsService.sendSms(request);
        return ResponseEntity.ok(new SmsResponse(status, "SMS request processed successfully"));
    }
}