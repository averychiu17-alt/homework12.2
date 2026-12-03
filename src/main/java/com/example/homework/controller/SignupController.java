package com.example.homework.controller;

import com.example.homework.service.SignupService;
import com.example.homework.dto.ApiModels.Signup;
import com.example.homework.dto.ApiModels.StudentView;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/signups")
public class SignupController {
    private final SignupService service;

    public SignupController(SignupService service) {
        this.service = service;
    }

    @PostMapping
    public StudentView signupStudent(@Valid @RequestBody Signup signup) {
        return service.signupStudent(signup);
    }

    @PutMapping
    public StudentView updateSignup(@Valid @RequestBody Signup signup) {
        return service.updateSignup(signup);
    }

    @DeleteMapping("/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSignup(@PathVariable Long studentId) {
        service.deleteSignup(studentId);
    }
}
