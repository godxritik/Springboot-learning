package dev.godxritik.crudOperations.controller;

import dev.godxritik.crudOperations.dto.CreateStudentRequestDto;
import dev.godxritik.crudOperations.dto.CreateStudentResponseDto;
import dev.godxritik.crudOperations.dto.UpdateStudentRequestDto;
import dev.godxritik.crudOperations.dto.UpdateStudentResponseDto;
import dev.godxritik.crudOperations.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable long id){
        CreateStudentResponseDto studentResponse = studentService.getStudent(id);
        if (studentResponse == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResponse);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudents(){
        List<CreateStudentResponseDto> studentList = studentService.getAllStudents();
        if (studentList == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto createStudentRequestDto){
        CreateStudentResponseDto createdStudent = studentService.createStudent(createStudentRequestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent) ;
    }

    @PutMapping
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam long id, @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        UpdateStudentResponseDto studentResponse = studentService.updateStudent(id, updateStudentRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(studentResponse);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteStudent(@RequestParam long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String> softDeleteStudent(@RequestParam long id){
        studentService.deleteStudentSoftly(id);
        return ResponseEntity.noContent().build();
    }

}
