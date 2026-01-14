package com.meesho.sms_sender.model;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class SmsRequest {
    private String phoneNumber;
    private String message;
    private String sentAt;

    public SmsRequest() {
        this.sentAt = OffsetDateTime.now(ZoneOffset.UTC).toString();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public String getSentAt() {
        return sentAt;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
