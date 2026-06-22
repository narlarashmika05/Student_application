package com.example.student;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.User;

public interface UserRepository
        extends JpaRepository<User, Long> {

    User findByUsername(String username);
}