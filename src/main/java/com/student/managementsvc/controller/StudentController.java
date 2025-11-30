package com.student.managementsvc.controller;

import lombok.RequiredArgsConstructor;
import com.student.managementsvc.dto.StudentRequest;
import com.student.managementsvc.dto.StudentResponse;
import com.student.managementsvc.service.StudentService;
import org.springframework.data.domain.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // --------------------- CREATE ---------------------
    @PostMapping
    public StudentResponse create(@RequestBody StudentRequest request) {
        log.info("Creating student: {}", request.getEmail());
        return studentService.createStudent(request);
    }

    // --------------------- UPDATE ---------------------
    @PutMapping("/{id}")
    public StudentResponse update(
            @PathVariable Long id,
            @RequestBody StudentRequest request
    ) {
        return studentService.updateStudent(id, request);
    }

    // --------------------- GET BY ID ---------------------
    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable Long id) {
        log.info("Fetching student with id: {}", id);
        return studentService.getStudentById(id);
    }

    // --------------------- LIST / PAGINATED ---------------------
    @GetMapping
    public Page<StudentResponse> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String order,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email
    ) {
        log.info("Listing students page={}, size={}, sortBy={}, order={}, name={}, email={}",
                page, size, sortBy, order, name, email);
        return studentService.listStudents(page, size, sortBy, order, name, email);
    }

    // --------------------- DELETE ---------------------
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        log.warn("Deleting student with id: {}", id);
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    // --------------------- GET BY EMAIL ---------------------
    @GetMapping("/search/email")
    public Page<StudentResponse> searchByEmail(
            @RequestParam String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        log.info("Fetching student with email: {}", email);
        return studentService.searchByEmail(email, page, size);
    }

    // --------------------- GET BY NAME ---------------------
    @GetMapping("/search/name")
    public Page<StudentResponse> searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        log.info("Fetching student with name: {}", name);
        return studentService.searchByName(name, page, size);
    }

    // --------------------- GET BY AGE RANGE ---------------------
    @GetMapping("/search/age-range")
    public Page<StudentResponse> searchByAgeRange(
            @RequestParam Integer min,
            @RequestParam Integer max,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        log.info("Fetching student between age group: {}-{}", min, max);
        return studentService.searchByAgeRange(min, max, page, size);
    }

}
