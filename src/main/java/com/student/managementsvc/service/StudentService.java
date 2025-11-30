package com.student.managementsvc.service;

import com.student.managementsvc.dto.StudentRequest;
import com.student.managementsvc.dto.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    /**
     * Create a new student.
     * @param request create DTO
     * @return created student response
     */
    StudentResponse createStudent(StudentRequest request);

    /**
     * Update an existing student.
     * @param id student id
     * @param request update DTO
     * @return updated student response
     */
    StudentResponse updateStudent(Long id, StudentRequest request);

    // Get a student by id
    StudentResponse getStudentById(Long id);

    // List students (paged)
    Page<StudentResponse> listStudents(int page, int size, String sortBy, String order, String name, String email);

    // Delete a student
    void deleteStudent(Long id);

    // Get a student by email
    Page<StudentResponse> searchByEmail(String email, int page, int size);

    // Get a Student by name
    Page<StudentResponse> searchByName(String name, int page, int size);

    // Get a student by age range
    Page<StudentResponse> searchByAgeRange(Integer min, Integer max, int page, int size);

}