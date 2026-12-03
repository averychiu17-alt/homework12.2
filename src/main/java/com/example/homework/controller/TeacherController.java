package com.example.homework.controller;

import com.example.homework.service.TeacherService;
import com.example.homework.dto.ApiModels.Profile;
import com.example.homework.dto.ApiModels.TeacherView;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherView create(@Valid @RequestBody Profile profile) {
        return service.create(profile);
    }

    @GetMapping
    public List<TeacherView> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public TeacherView get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public TeacherView update(@PathVariable Long id, @Valid @RequestBody Profile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
