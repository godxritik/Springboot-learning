package dev.godxritik.crudDTO.controller;

import dev.godxritik.crudDTO.entity.Student;
import dev.godxritik.crudDTO.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public ResponseEntity<Student> create(@RequestBody Student newStudent){
        Student studentResponse = studentService.createStudent(newStudent);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponse);
    }

}
