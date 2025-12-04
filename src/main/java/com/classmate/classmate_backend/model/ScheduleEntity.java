package com.classmate.classmate_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "schedules")  // ใช้ตัวเล็กทั้งหมด ปลอดภัยกว่า
@Data
@NoArgsConstructor
public class ScheduleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private String room;
    private String teacher;

    // ❗ เปลี่ยนชื่อ column เพราะ "day" เป็น keyword ของ H2
    @Column(name = "day_of_week")
    private String day;

    @Column(name = "start_time")
    private String startTime;

    @Column(name = "end_time")
    private String endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;
}