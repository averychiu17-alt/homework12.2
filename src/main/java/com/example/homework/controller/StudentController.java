package com.example.homework.controller;

import com.example.homework.service.StudentService;
import com.example.homework.dto.ApiModels.Profile;
import com.example.homework.dto.ApiModels.StudentView;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentView create(@Valid @RequestBody Profile profile) {
        return service.create(profile);
    }

    @GetMapping
    public List<StudentView> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public StudentView get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public StudentView update(@PathVariable Long id, @Valid @RequestBody Profile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
