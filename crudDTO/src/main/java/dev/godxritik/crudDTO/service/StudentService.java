package dev.godxritik.crudDTO.service;

import dev.godxritik.crudDTO.entity.Student;
import dev.godxritik.crudDTO.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student newStudent){
        return studentRepository.save(newStudent);
    }

}
