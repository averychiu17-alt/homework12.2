package com.example.homework;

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

    protected Student() {}

    Long getId() { return id; }
    String getName() { return name; }
    String getAddress() { return address; }
    Long getTeacherId() { return teacherId; }

    void updateProfile(String name, String address) {
        this.name = name;
        this.address = address;
    }

    void assignTeacher(Teacher teacher) {
        this.teacher = teacher;
        this.teacherId = teacher == null ? null : teacher.getId();
    }
}
