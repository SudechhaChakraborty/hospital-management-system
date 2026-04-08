package com.example.hospital_management_system.service;



import com.example.hospital_management_system.config.JwtService;
import com.example.hospital_management_system.dto.AuthRequest;
import com.example.hospital_management_system.dto.AuthResponse;
import com.example.hospital_management_system.entity.Role;
import com.example.hospital_management_system.entity.User;
import com.example.hospital_management_system.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerUser(AuthRequest request){

        if(userRepository.existsByEmail(request.getEmail())){
            return "User already exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        user.setRole(Role.ADMIN);

        userRepository.save(user);

        return "User registered successfully";
    }

    public AuthResponse loginUser(AuthRequest request){

        User user =
                userRepository.findByEmail(
                                request.getEmail())
                        .orElse(null);

        if(user==null){
            return new AuthResponse(null,
                    "User not found");
        }

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())){

            return new AuthResponse(null,
                    "Invalid password");
        }

        String token =
                jwtService.generateToken(
                        user.getEmail());

        return new AuthResponse(
                token,
                "Login successful");
    }
}