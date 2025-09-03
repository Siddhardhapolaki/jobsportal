package com.example.jobsportal.controller;

import com.example.jobsportal.model.User;
import com.example.jobsportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173") // allow React frontend
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signin")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // Optional: check if email exists
        System.out.println("user data: "+ user);
        if (userService.findByEmail(user.getEmail()) != null) {
            // throw new RuntimeException("Email already exists!");
             return ResponseEntity
                .status(HttpStatus.CONFLICT) // 409 Conflict
                .body("Email already exists!");
        }
         User savedUser = userService.saveUser(user);

    return ResponseEntity
            .status(HttpStatus.CREATED) // 201 Created
            .body(savedUser); // Will be sent as JSON
    }
}

