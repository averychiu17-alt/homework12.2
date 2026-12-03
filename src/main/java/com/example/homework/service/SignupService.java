package com.example.homework.service;

import com.example.homework.dto.ApiModels.Signup;
import com.example.homework.dto.ApiModels.StudentView;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class SignupService {
    private final StudentService students;
    private final TeacherService teachers;

    public SignupService(StudentService students, TeacherService teachers) {
        this.students = students;
        this.teachers = teachers;
    }

    public StudentView signupStudent(Signup signup) {
        var student = students.require(signup.studentId());
        if (student.getTeacherId() != null && !student.getTeacherId().equals(signup.teacherId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Student already has a teacher");
        }
        student.assignTeacher(teachers.require(signup.teacherId()));
        return StudentView.from(student);
    }

    public StudentView updateSignup(Signup signup) {
        var student = students.require(signup.studentId());
        if (student.getTeacherId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student has no signup");
        }
        student.assignTeacher(teachers.require(signup.teacherId()));
        return StudentView.from(student);
    }

    public void deleteSignup(Long studentId) {
        students.require(studentId).assignTeacher(null);
    }
}
