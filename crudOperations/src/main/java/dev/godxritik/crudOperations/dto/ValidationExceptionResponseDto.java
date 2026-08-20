package dev.godxritik.crudOperations.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
public class ValidationExceptionResponseDto {

    private LocalDateTime timeStamp;
    private int stausCode;
    private String error;
    private String message;
    private String path;

    private Map<String,String> fieldErrors;


}
