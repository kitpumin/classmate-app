package com.classmate.classmate_backend.service;

import com.classmate.classmate_backend.model.NoteEntity;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepo;

    public NoteService(NoteRepository noteRepo) {
        this.noteRepo = noteRepo;
    }

    public NoteEntity create(NoteEntity note, UserEntity user) {
        note.setUser(user);
        return noteRepo.save(note);
    }

    public List<NoteEntity> getNotes(UserEntity user) {
        return noteRepo.findByUser(user);
    }
}