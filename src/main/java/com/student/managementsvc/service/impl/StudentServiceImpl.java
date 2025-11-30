package com.student.managementsvc.service.impl;

import com.student.managementsvc.adapter.StudentDBAdapter;
import com.student.managementsvc.dto.StudentRequest;
import com.student.managementsvc.dto.StudentResponse;
import com.student.managementsvc.entity.Student;
import com.student.managementsvc.exception.ConflictException;
import com.student.managementsvc.exception.ResourceNotFoundException;
import com.student.managementsvc.mapper.StudentMapper;
import com.student.managementsvc.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentDBAdapter adapter;

    // ---------------- CREATE ----------------
    @Override
    @Transactional
    public StudentResponse createStudent(StudentRequest request) {

        log.info("StudentServiceImpl :: createStudent :: Creating student with email= {}", request.getEmail());
        log.debug("StudentServiceImpl :: createStudent :: Create payload= {}", request);

        if (adapter.existsByEmail(request.getEmail())) {
            log.warn("StudentServiceImpl :: createStudent :: Email already exists= {}", request.getEmail());
            throw new ConflictException("StudentServiceImpl :: createStudent :: Email already exists: " + request.getEmail());
        }

        Student entity = StudentMapper.toEntity(request);
        Student saved = adapter.save(entity);

        log.info("StudentServiceImpl :: createStudent :: Student created successfully id= {}", saved.getId());
        return StudentMapper.toResponse(saved);
    }

    // ---------------- UPDATE ----------------
    @Override
    @Transactional
    public StudentResponse updateStudent(Long id, StudentRequest request) {

        log.info("StudentServiceImpl :: updateStudent :: Updating student id= {}", id);
        log.debug("StudentServiceImpl :: updateStudent :: Update payload= {}", request);

        Student existing = adapter.findById(id).orElseThrow(() -> {
            log.error("StudentServiceImpl :: updateStudent :: Student not found id= {}", id);
            return new ResourceNotFoundException("StudentServiceImpl :: updateStudent :: Student", id);
        });

        // Email change validation
        if (request.getEmail() != null && !request.getEmail().equalsIgnoreCase(existing.getEmail())) {

            log.debug("StudentServiceImpl :: updateStudent :: Checking email uniqueness for= {}", request.getEmail());

            if (adapter.existsByEmail(request.getEmail())) {
                log.warn("StudentServiceImpl :: updateStudent :: Email conflict detected= {}", request.getEmail());
                throw new ConflictException("StudentServiceImpl :: updateStudent :: Email already exists: " + request.getEmail());
            }

            existing.setEmail(request.getEmail());
        }

        if (request.getFirstName() != null) existing.setFirstName(request.getFirstName());
        if (request.getLastName() != null) existing.setLastName(request.getLastName());
        if (request.getAge() != null) existing.setAge(request.getAge());

        Student updated = adapter.save(existing);

        log.info("StudentServiceImpl :: updateStudent :: Student updated id= {}", id);
        return StudentMapper.toResponse(updated);
    }

    // ---------------- GET BY ID ----------------
    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {

        log.info("StudentServiceImpl :: getStudentById :: Fetching student id= {}", id);

        Student student = adapter.findById(id).orElseThrow(() -> {
            log.error("StudentServiceImpl :: getStudentById :: Student not found id= {}", id);
            return new ResourceNotFoundException("StudentServiceImpl :: getStudentById :: Student", id);
        });

        log.debug("StudentServiceImpl :: getStudentById :: Student data fetched id= {}", id);
        return StudentMapper.toResponse(student);
    }

    // ---------------- LIST + PAGING + SORT + FILTER ----------------
    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> listStudents(int page, int size, String sortBy, String order, String name, String email) {

        log.info("StudentServiceImpl :: listStudents :: Listing students page= {}, size= {}, sortBy= {}, order= {}, name= {}, email= {}", page, size, sortBy, order, name, email);

        log.debug("StudentServiceImpl :: listStudents :: Pagination=page {} size {}", page, size);
        log.debug("StudentServiceImpl :: listStudents :: Sorting=sortBy {} order {}", sortBy, order);
        log.debug("StudentServiceImpl :: listStudents :: Filters=name {} email {}", name, email);

        Sort sort = Sort.unsorted();
        if (sortBy != null && !sortBy.isBlank()) {
            sort = (order != null && order.equalsIgnoreCase("desc")) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> result;

        if (email != null && !email.isBlank()) {
            log.info("StudentServiceImpl :: listStudents :: Executing email filter: {}", email);
            result = adapter.findByEmail(email, pageable);
        } else if (name != null && !name.isBlank()) {
            log.info("StudentServiceImpl :: listStudents :: Executing name filter: {}", name);
            result = adapter.findByName(name, pageable);
        } else {
            log.info("StudentServiceImpl :: listStudents :: No filters applied, fetching all students");
            result = adapter.findAll(pageable);
        }

        log.info("StudentServiceImpl :: listStudents :: Total students returned= {}", result.getTotalElements());
        return result.map(StudentMapper::toResponse);
    }

    // ---------------- SEARCH BY EMAIL ----------------
    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> searchByEmail(String email, int page, int size) {

        log.info("StudentServiceImpl :: searchByEmail :: Searching by email= {}", email);
        log.debug("StudentServiceImpl :: searchByEmail :: Paging request page= {}, size= {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Student> result = adapter.findByEmail(email, pageable);

        log.info("StudentServiceImpl :: searchByEmail :: Found {} results for email= {}", result.getTotalElements(), email);
        return result.map(StudentMapper::toResponse);
    }

    // ---------------- SEARCH BY NAME ----------------
    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> searchByName(String name, int page, int size) {

        log.info("StudentServiceImpl :: searchByName :: Searching by name containing= {}", name);
        log.debug("StudentServiceImpl :: searchByName :: Paging page= {}, size= {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Student> result = adapter.findByName(name, pageable);

        log.info("StudentServiceImpl :: searchByName :: Found {} matches for name= {}", result.getTotalElements(), name);
        return result.map(StudentMapper::toResponse);
    }

    // ---------------- SEARCH BY AGE RANGE ----------------
    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> searchByAgeRange(Integer min, Integer max, int page, int size) {

        log.info("StudentServiceImpl :: searchByAgeRange :: Searching by age range {} to {}", min, max);
        log.debug("StudentServiceImpl :: searchByAgeRange :: Paging page= {}, size= {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Student> result = adapter.findByAgeRange(min, max, pageable);

        log.info("StudentServiceImpl :: searchByAgeRange :: Found {} results in age range {}-{}", result.getTotalElements(), min, max);

        return result.map(StudentMapper::toResponse);
    }

    // ---------------- DELETE ----------------
    @Override
    @Transactional
    public void deleteStudent(Long id) {

        log.warn("StudentServiceImpl :: deleteStudent :: Deleting student id= {}", id);

        adapter.findById(id).orElseThrow(() -> {
            log.error("StudentServiceImpl :: deleteStudent :: Cannot delete, student not found id= {}", id);
            return new ResourceNotFoundException("StudentServiceImpl :: deleteStudent :: Student", id);
        });

        adapter.delete(id);

        log.info("StudentServiceImpl :: deleteStudent :: Student deleted id= {}", id);
    }
}