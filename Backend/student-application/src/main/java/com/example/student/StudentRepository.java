package com.example.student;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.Student;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}