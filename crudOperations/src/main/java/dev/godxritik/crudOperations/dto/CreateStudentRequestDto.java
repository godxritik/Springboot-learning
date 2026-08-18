package dev.godxritik.crudOperations.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateStudentRequestDto {

    @NotBlank(message = "name cannot be null/empty or blank")
    @Size(min = 2, max = 50, message = "name must be within 2-50 character")
    private String name;

    @Min(value = 18)
    @Max(value = 120)
    private int age;

    @Email
    private String email;

    @NotNull
    private Integer rollNo;

    @NotBlank
    private String subject;

}
