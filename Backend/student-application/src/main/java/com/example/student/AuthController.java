package com.example.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.student.User;
import com.example.student.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/register")
    public String register(
            @RequestBody User user) {

        repo.save(user);

        return "Registration Successful";
    }

    @PostMapping("/login")
    public String login(
            @RequestBody User user) {

        User dbUser =
        repo.findByUsername(user.getUsername());

        if(dbUser != null &&
           dbUser.getPassword()
           .equals(user.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Credentials";
    }
}