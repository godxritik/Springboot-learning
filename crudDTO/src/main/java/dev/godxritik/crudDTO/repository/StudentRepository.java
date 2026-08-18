package dev.godxritik.crudDTO.repository;

import dev.godxritik.crudDTO.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
