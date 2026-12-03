package com.example.homework.entity;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;

    @Column(name = "teacher_id")
    private Long teacherId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", insertable = false, updatable = false)
    private Teacher teacher;

    public Student() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public Long getTeacherId() { return teacherId; }

    public void updateProfile(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void assignTeacher(Teacher teacher) {
        this.teacher = teacher;
        this.teacherId = teacher == null ? null : teacher.getId();
    }
}
