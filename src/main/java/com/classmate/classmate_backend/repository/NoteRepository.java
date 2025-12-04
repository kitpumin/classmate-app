package com.classmate.classmate_backend.repository;

import com.classmate.classmate_backend.model.NoteEntity;
import com.classmate.classmate_backend.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<NoteEntity, Long> {
    List<NoteEntity> findByUser(UserEntity user);
}