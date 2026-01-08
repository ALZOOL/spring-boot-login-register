package com.example.login_register.user.dto;


import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {

    private String message;
    private Map<String, String> details;
    private LocalDateTime timestamp;

    public ErrorResponse(String message, Map<String, String> details, LocalDateTime timestamp) {
        this.message = message;
        this.details = details;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, String> getDetails() {
        return details;
    }

    public void setDetails(Map<String, String> details) {
        this.details = details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
