package com.training.repository;

import com.training.model.Student;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void save(Student student) { students.add(student); }

    public List<Student> findAll() { return new ArrayList<>(students); }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void update(Student student) {
        Student existing = findById(student.getId());
        if (existing != null) {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setCourse(student.getCourse());
        }
    }

    public void deleteById(int id) {
        students.removeIf(s -> s.getId() == id);
    }

    public List<Student> searchByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}