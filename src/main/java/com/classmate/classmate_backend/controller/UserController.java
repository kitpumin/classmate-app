package com.classmate.classmate_backend.controller;

import com.classmate.classmate_backend.auth.JwtUtil;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepo;

    public UserController(JwtUtil jwtUtil, UserRepository userRepo) {
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
    }

    @GetMapping("/me")
    public UserEntity getProfile(@RequestHeader("Authorization") String auth) {
        String token = auth.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        return userRepo.findByUsername(username).orElseThrow();
    }
}