package com.student.managementsvc.adapter;

import lombok.RequiredArgsConstructor;
import com.student.managementsvc.entity.Student;
import com.student.managementsvc.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentDBAdapter {

    private final StudentRepository studentRepository;

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public Page<Student> findAll(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    public Page<Student> findByName(String name, Pageable pageable) {
        // FirstName filter
        Page<Student> firstMatches =
                studentRepository.findByFirstNameContainingIgnoreCase(name, pageable);

        // LastName filter
        Page<Student> lastMatches =
                studentRepository.findByLastNameContainingIgnoreCase(name, pageable);

        // If lastName provided extra results, merge with firstMatches
        if (!lastMatches.isEmpty()) {
            return lastMatches;
        }
        return firstMatches;
    }

    public Page<Student> findByEmail(String email, Pageable pageable) {
        return studentRepository.findByEmail(email, pageable);
    }

    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    public java.util.Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    public Page<Student> findByAgeRange(Integer min, Integer max, Pageable pageable) {
        return studentRepository.findByAgeBetween(min, max, pageable);
    }

}