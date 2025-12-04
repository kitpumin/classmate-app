package com.classmate.classmate_backend.controller;

import com.classmate.classmate_backend.auth.JwtUtil;
import com.classmate.classmate_backend.model.ScheduleEntity;
import com.classmate.classmate_backend.model.UserEntity;
import com.classmate.classmate_backend.repository.UserRepository;
import com.classmate.classmate_backend.service.ScheduleService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepo;

    public ScheduleController(ScheduleService scheduleService, JwtUtil jwtUtil, UserRepository userRepo) {
        this.scheduleService = scheduleService;
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
    }

    // ดึง user จาก token
    private UserEntity getUser(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        return userRepo.findByUsername(username).orElseThrow();
    }

    // ➤ CREATE
    @PostMapping
    public ScheduleEntity createSchedule(@RequestHeader("Authorization") String auth,
                                         @RequestBody ScheduleEntity schedule) {
        UserEntity user = getUser(auth);
        return scheduleService.createSchedule(schedule, user);
    }

    // ➤ GET ALL (ของ user นั้น)
    @GetMapping("/all")
    public List<ScheduleEntity> getAll(@RequestHeader("Authorization") String auth) {
        UserEntity user = getUser(auth);
        return scheduleService.getAllSchedule(user);
    }

    // ➤ GET BY DAY (MON/TUE/WED/…)
    @GetMapping("/{day}")
    public List<ScheduleEntity> getByDay(@RequestHeader("Authorization") String auth,
                                         @PathVariable String day) {
        UserEntity user = getUser(auth);
        return scheduleService.getScheduleByDay(day, user);
    }

    // ➤ GET TODAY
    @GetMapping("/today")
    public List<ScheduleEntity> today(@RequestHeader("Authorization") String auth) {
        UserEntity user = getUser(auth);
        return scheduleService.getTodaySchedule(user);
    }

    // ➤ EDIT (UPDATE)
    @PutMapping("/{id}")
    public ScheduleEntity update(@RequestHeader("Authorization") String auth,
                                 @PathVariable Long id,
                                 @RequestBody ScheduleEntity updated) {
        UserEntity user = getUser(auth);
        return scheduleService.updateSchedule(id, updated, user);
    }

    // ➤ DELETE
    @DeleteMapping("/{id}")
    public String delete(@RequestHeader("Authorization") String auth,
                         @PathVariable Long id) {
        UserEntity user = getUser(auth);
        scheduleService.deleteSchedule(id, user);
        return "Schedule deleted successfully";
    }
}