package com.meesho.sms_sender.model;

public class SmsEvent {
    private String phoneNumber;
    private String message;
    private String status;
    private String sentAt;

    public SmsEvent(SmsRequest request, String status) {
        this.phoneNumber = request.getPhoneNumber();
        this.message = request.getMessage();
        this.status = status;
        this.sentAt = request.getSentAt();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public String getSentAt() {
        return sentAt;
    }
}
