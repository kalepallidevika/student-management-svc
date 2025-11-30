package com.student.managementsvc.mapper;

import com.student.managementsvc.dto.StudentRequest;
import com.student.managementsvc.dto.StudentResponse;
import com.student.managementsvc.entity.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequest r) {
        Student s = new Student();
        s.setFirstName(r.getFirstName());
        s.setLastName(r.getLastName());
        s.setEmail(r.getEmail());
        s.setAge(r.getAge());
        return s;
    }

    public static StudentResponse toResponse(Student s) {
        return StudentResponse.builder()
                .id(s.getId())
                .firstName(s.getFirstName())
                .lastName(s.getLastName())
                .email(s.getEmail())
                .age(s.getAge())
                .build();
    }
}
