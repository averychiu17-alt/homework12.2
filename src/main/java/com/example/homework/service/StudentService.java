package com.example.homework.service;

import com.example.homework.entity.Student;
import com.example.homework.repository.StudentRepository;
import com.example.homework.dto.ApiModels.Profile;
import com.example.homework.dto.ApiModels.StudentView;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public StudentView create(Profile profile) {
        var entity = new Student();
        entity.updateProfile(profile.name(), profile.address());
        return StudentView.from(repository.save(entity));
    }

    public List<StudentView> list() {
        return repository.findAll(Sort.by("id")).stream().map(StudentView::from).toList();
    }

    public StudentView get(Long id) {
        return StudentView.from(require(id));
    }

    @Transactional
    public StudentView update(Long id, Profile profile) {
        var entity = require(id);
        entity.updateProfile(profile.name(), profile.address());
        return StudentView.from(entity);
    }

    @Transactional
    public void delete(Long id) {
        var entity = require(id);
        repository.delete(entity);
    }

    Student require(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + id + " not found"));
    }
}
