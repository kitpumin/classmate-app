package com.classmate.classmate_backend.dto;

public record AuthRequestDTO(
        String username,
        String email,
        String password
) {}