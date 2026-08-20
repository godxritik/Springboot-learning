package dev.godxritik.crudOperations.dto;

import lombok.Data;

import java.time.LocalDateTime;

public class ExceptionResponseDto {
    private LocalDateTime timeStamp;
    private int stausCode;
    private String error;
    private String message;
    private String path;

    public ExceptionResponseDto(LocalDateTime timeStamp, int stausCode, String error, String message, String path) {
        this.timeStamp = timeStamp;
        this.stausCode = stausCode;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public int getStausCode() {
        return stausCode;
    }

    public void setStausCode(int stausCode) {
        this.stausCode = stausCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
