package com.training.service;

import com.training.model.Student;
import com.training.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    // Constructor Injection: Spring will give repository object automatically
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {
        if (repository.findById(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }
        repository.save(student);
        System.out.println("Student added successfully.");
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id);
    }

    public void updateStudent(Student student) {
        if (repository.findById(student.getId()) == null) {
            System.out.println("Student not found!");
            return;
        }
        repository.update(student);
        System.out.println("Student updated successfully.");
    }

    public void deleteStudent(int id) {
        if (repository.findById(id) == null) {
            System.out.println("Student not found!");
            return;
        }
        repository.deleteById(id);
        System.out.println("Student deleted successfully.");
    }

    public List<Student> searchStudents(String name) {
        return repository.searchByName(name);
    }
}