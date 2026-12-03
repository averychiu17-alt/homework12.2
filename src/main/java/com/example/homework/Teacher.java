package com.example.homework;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;

    @OneToMany(mappedBy = "teacher")
    private Set<Student> students = new HashSet<>();

    protected Teacher() {}

    Long getId() { return id; }
    String getName() { return name; }
    String getAddress() { return address; }
    Set<Student> getStudents() { return students; }

    void updateProfile(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
