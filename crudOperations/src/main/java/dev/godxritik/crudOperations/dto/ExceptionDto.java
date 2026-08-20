package dev.godxritik.crudOperations.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExceptionDto {

    private LocalDateTime timeStamp;
    private int stausCode;
    private String error;
    private String message;
    private String path;

}
