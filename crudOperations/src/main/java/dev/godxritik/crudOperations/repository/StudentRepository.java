package dev.godxritik.crudOperations.repository;

import dev.godxritik.crudOperations.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByIdAndDeletedIsFalse(long id);

    List<Student> findByDeletedFalse();

    boolean existsByEmail(String email);
}
