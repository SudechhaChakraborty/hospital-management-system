package com.example.hospital_management_system.controller;


import com.example.hospital_management_system.dto.AuthRequest;
import com.example.hospital_management_system.dto.AuthResponse;
import com.example.hospital_management_system.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request){

        return authService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request){

        return authService.loginUser(request);
    }
}