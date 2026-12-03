package com.example.homework.dto;

import com.example.homework.entity.Student;
import com.example.homework.entity.Teacher;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Comparator;
import java.util.List;

public final class ApiModels {
    private ApiModels() {}

    public record Profile(@NotBlank String name, String address) {}

    public record Signup(@NotNull @Positive Long studentId, @NotNull @Positive Long teacherId) {}

    public record StudentView(Long id, String name, String address, Long teacherId) {
        public static StudentView from(Student student) {
            return new StudentView(student.getId(), student.getName(), student.getAddress(), student.getTeacherId());
        }
    }

    public record TeacherView(Long id, String name, String address, List<StudentView> students) {
        public static TeacherView from(Teacher teacher) {
            var students = teacher.getStudents().stream()
                .sorted(Comparator.comparing(Student::getId))
                .map(StudentView::from)
                .toList();
            return new TeacherView(teacher.getId(), teacher.getName(), teacher.getAddress(), students);
        }
    }
}
