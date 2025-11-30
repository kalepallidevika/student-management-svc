package com.student.managementsvc.repository;

import com.student.managementsvc.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);   // to check duplicates

    // Filtering
    Page<Student> findByFirstNameContainingIgnoreCase(String firstName, Pageable pageable);
    Page<Student> findByLastNameContainingIgnoreCase(String lastName, Pageable pageable);
    Page<Student> findByEmail(String email, Pageable pageable);
    Page<Student> findByAgeBetween(Integer min, Integer max, Pageable pageable);

}
