package com.sgic.mappertest.repository;

import com.sgic.mappertest.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);

    List<Student> findByEmailContainingIgnoreCase(String email);
    List<Student> findByFirstNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String firstName, String email);
}
