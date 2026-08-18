package dev.godxritik.crudOperations.service;

import dev.godxritik.crudOperations.dto.CreateStudentRequestDto;
import dev.godxritik.crudOperations.dto.CreateStudentResponseDto;
import dev.godxritik.crudOperations.dto.UpdateStudentRequestDto;
import dev.godxritik.crudOperations.dto.UpdateStudentResponseDto;
import dev.godxritik.crudOperations.entity.Student;
import dev.godxritik.crudOperations.exception.DuplicateResourceException;
import dev.godxritik.crudOperations.exception.ResourceNotFoundException;
import dev.godxritik.crudOperations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto) {
        Student student = mapToEntity(createStudentRequestDto);

        if (emailExists(student)) {
            throw new DuplicateResourceException("Student with the email : '" + student.getEmail() + "' already exists");
        }

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        Student studentResponse = studentRepository.save(student);
        return mapToDto(studentResponse);
    }


    public CreateStudentResponseDto getStudent(long id) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student with the id : " + id + " not found"));
        return mapToDto(student);
    }

    public List<CreateStudentResponseDto> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedFalse();
        return studentList.stream().map(this::mapToDto).toList();
    }

    public UpdateStudentResponseDto updateStudent(long id, UpdateStudentRequestDto student) {
        Student existingStudent = studentRepository.findByIdAndDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student with " + id + " not found"));

        existingStudent.setName(student.getName());
        existingStudent.setRollNo(student.getRollNo());
        existingStudent.setSubject(student.getSubject());
        existingStudent.setAge(student.getAge());
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(  existingStudent);
        return mapToUpdateDto(savedStudent);
    }

    public void deleteStudent(long id) {
        Student studentToDelete = studentRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("student with the id : "+ id + " not found"));
        studentRepository.delete(studentToDelete);
    }

    public void deleteStudentSoftly(long id) {
        Student studentToDelete = studentRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("student with the id : "+ id + " not found"));
        studentToDelete.setDeleted(true);
        studentRepository.save(studentToDelete);
    }

    private Student mapToEntity(CreateStudentRequestDto createStudentRequestDto) {
        Student student = new Student();

        student.setName(createStudentRequestDto.getName());
        student.setAge((createStudentRequestDto.getAge()));
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setSubject(createStudentRequestDto.getSubject());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto studentResponseDto = new CreateStudentResponseDto();

        studentResponseDto.setId(student.getId());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setRollNo(student.getRollNo());
        studentResponseDto.setSubject(student.getSubject());
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());
        studentResponseDto.setMessage("Student record saved");

        return studentResponseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto updateStudentResponseDto = new UpdateStudentResponseDto();

        updateStudentResponseDto.setId(student.getId());
        updateStudentResponseDto.setName(student.getName());
        updateStudentResponseDto.setAge(student.getAge());
        updateStudentResponseDto.setEmail(student.getEmail());
        updateStudentResponseDto.setRollNo(student.getRollNo());
        updateStudentResponseDto.setSubject(student.getSubject());
        updateStudentResponseDto.setUpdatedAt(student.getUpdatedAt());
        updateStudentResponseDto.setMessage("Student record saved");

        return updateStudentResponseDto;
    }

    private boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }

}
