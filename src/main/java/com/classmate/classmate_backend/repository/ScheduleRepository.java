package com.classmate.classmate_backend.repository;

import com.classmate.classmate_backend.model.ScheduleEntity;
import com.classmate.classmate_backend.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<ScheduleEntity, Long> {

    List<ScheduleEntity> findByUser(UserEntity user);

    List<ScheduleEntity> findByDayAndUser(String day, UserEntity user);
}