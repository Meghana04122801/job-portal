package com.jobportal.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobportal.backend.entity.User;
import com.jobportal.backend.jwt.JwtUtil;
import com.jobportal.backend.repository.UserRepository;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER API
    @PostMapping("/api/users/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        if (userRepository.findByEmail(user.getEmail()) != null) {
            return ResponseEntity.badRequest().body("Email already registered");
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        return ResponseEntity.ok(userRepository.save(user));
    }

    // LOGIN API
    @PostMapping("/api/users/login")
    public ResponseEntity<String> login(@RequestBody User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser != null &&
           existingUser.getPassword().equals(user.getPassword())) {

            return ResponseEntity.ok(JwtUtil.generateToken(user.getEmail()));
        }

        return ResponseEntity.badRequest().body("Invalid Email or Password");
    }
}
