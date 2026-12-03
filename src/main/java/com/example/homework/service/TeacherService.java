package com.example.homework.service;

import com.example.homework.entity.Student;
import com.example.homework.entity.Teacher;
import com.example.homework.repository.TeacherRepository;
import com.example.homework.dto.ApiModels.Profile;
import com.example.homework.dto.ApiModels.TeacherView;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class TeacherService {
    private final TeacherRepository repository;

    public TeacherService(TeacherRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TeacherView create(Profile profile) {
        var entity = new Teacher();
        entity.updateProfile(profile.name(), profile.address());
        return TeacherView.from(repository.save(entity));
    }

    public List<TeacherView> list() {
        return repository.findAll(Sort.by("id")).stream().map(TeacherView::from).toList();
    }

    public TeacherView get(Long id) {
        return TeacherView.from(require(id));
    }

    @Transactional
    public TeacherView update(Long id, Profile profile) {
        var entity = require(id);
        entity.updateProfile(profile.name(), profile.address());
        return TeacherView.from(entity);
    }

    @Transactional
    public void delete(Long id) {
        var entity = require(id);
        for (Student student : entity.getStudents()) {
            student.assignTeacher(null);
        }

        repository.delete(entity);
    }

    Teacher require(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher " + id + " not found"));
    }
}
