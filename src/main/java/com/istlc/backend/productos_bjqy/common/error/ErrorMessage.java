package com.istlc.backend.productos_bjqy.common.error;

import java.time.LocalDateTime;

public class ErrorMessage {
    private Integer status;
    private String error;
    private String message;
    private String path;
    private LocalDateTime timestamp;

    public ErrorMessage(Integer status, String error, String message, String path) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    public Integer getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
