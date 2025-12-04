package com.classmate.classmate_backend.controller;

import com.classmate.classmate_backend.auth.JwtUtil;
import com.classmate.classmate_backend.model.NoteEntity;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.repository.UserRepository;
import com.classmate.classmate_backend.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    private final NoteService noteService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepo;

    public NoteController(NoteService noteService, JwtUtil jwtUtil, UserRepository userRepo) {
        this.noteService = noteService;
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
    }

    private UserEntity getUser(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        return userRepo.findByUsername(username).orElseThrow();
    }

    @PostMapping
    public NoteEntity create(@RequestHeader("Authorization") String auth,
                             @RequestBody NoteEntity note) {
        UserEntity user = getUser(auth);
        return noteService.create(note, user);
    }

    @GetMapping
    public List<NoteEntity> getNotes(@RequestHeader("Authorization") String auth) {
        UserEntity user = getUser(auth);
        return noteService.getNotes(user);
    }
}