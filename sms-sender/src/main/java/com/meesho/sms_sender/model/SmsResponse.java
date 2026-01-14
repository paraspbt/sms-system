package com.meesho.sms_sender.model;

public class SmsResponse {
    private String status;
    private String message;

    public SmsResponse() {
    }

    public SmsResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
