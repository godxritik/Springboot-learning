package dev.godxritik.crudOperations.dto;

import lombok.Data;

@Data
public class UpdateStudentRequestDto {

    private String name;
    private int age;
    private int rollNo;
    private String subject;

}
