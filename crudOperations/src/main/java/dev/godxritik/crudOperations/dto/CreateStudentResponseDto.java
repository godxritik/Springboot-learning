package dev.godxritik.crudOperations.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateStudentResponseDto {

    private long id;
    private String name;
    private int age;
    private String email;
    private int rollNo;
    private String subject;

    private String message;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
