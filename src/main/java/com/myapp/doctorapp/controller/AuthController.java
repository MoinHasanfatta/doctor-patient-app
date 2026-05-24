package com.myapp.doctorapp.controller;

import com.myapp.doctorapp.dto.LoginRequest;
import com.myapp.doctorapp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.myapp.doctorapp.dto.LoginRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;  // ← add this

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        // hardcoded for now
        if (request.getUsername().equals("admin") &&
                request.getPassword().equals("admin123")) {
            return jwtUtil.generateToken("admin", "ADMIN");
        }
        return "Invalid credentials";
    }
}