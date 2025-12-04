package com.classmate.classmate_backend.service;

import com.classmate.classmate_backend.model.ScheduleEntity;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.repository.ScheduleRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepo;

    public ScheduleService(ScheduleRepository scheduleRepo) {
        this.scheduleRepo = scheduleRepo;
    }

    // ➤ CREATE
    public ScheduleEntity createSchedule(ScheduleEntity schedule, UserEntity user) {
        schedule.setUser(user);
        return scheduleRepo.save(schedule);
    }

    // ➤ GET ALL (ของ user)
    public List<ScheduleEntity> getAllSchedule(UserEntity user) {
        return scheduleRepo.findByUser(user);
    }

    // ➤ GET BY DAY
    public List<ScheduleEntity> getScheduleByDay(String day, UserEntity user) {
        return scheduleRepo.findByDayAndUser(day.toUpperCase(), user);
    }

    // ➤ GET TODAY
    public List<ScheduleEntity> getTodaySchedule(UserEntity user) {
        String today = LocalDate.now()
                .getDayOfWeek()
                .getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
                .toUpperCase(); // MON, TUE, ...

        return scheduleRepo.findByDayAndUser(today, user);
    }

    // ➤ UPDATE
    public ScheduleEntity updateSchedule(Long id, ScheduleEntity updated, UserEntity user) {
        ScheduleEntity sc = scheduleRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        // ป้องกันแก้ของคนอื่น
        if (!sc.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized!");
        }

        sc.setSubject(updated.getSubject());
        sc.setRoom(updated.getRoom());
        sc.setTeacher(updated.getTeacher());
        sc.setDay(updated.getDay());
        sc.setStartTime(updated.getStartTime());
        sc.setEndTime(updated.getEndTime());

        return scheduleRepo.save(sc);
    }

    // ➤ DELETE
    public void deleteSchedule(Long id, UserEntity user) {
        ScheduleEntity sc = scheduleRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        // ป้องกันลบของคนอื่น
        if (!sc.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized!");
        }

        scheduleRepo.delete(sc);
    }
}