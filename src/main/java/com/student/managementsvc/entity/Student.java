package com.student.managementsvc.entity;

import jakarta.persistence.*;
import lombok.*;


/*** @Entity → Maps class to a database table
 // @Table (name = "students") → Table name
 // @Id → Primary key
 // @GeneratedValue → Auto-increment (MySQL)
 Lombok (@Data, @Builder, etc.) → Auto-generates getters/setters
 Hibernate will create table schema automatically (ddl-auto: update)
 ***/

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private Integer age;
}
