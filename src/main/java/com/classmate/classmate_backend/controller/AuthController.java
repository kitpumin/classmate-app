package com.classmate.classmate_backend.controller;

import com.classmate.classmate_backend.dto.AuthRequestDTO;
import com.classmate.classmate_backend.dto.AuthResponseDTO;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserEntity> register(@RequestBody AuthRequestDTO req) {
        UserEntity user = authService.registerUser(req);
        return ResponseEntity.status(201).body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO req) {
        AuthResponseDTO token = authService.loginUser(req);
        return ResponseEntity.ok(token);
    }
}