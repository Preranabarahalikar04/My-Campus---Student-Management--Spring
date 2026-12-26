package com.training.repository;

import com.training.model.Student;
import java.util.List;

public interface StudentRepository {
    void save(Student student);
    List<Student> findAll();
    Student findById(int id);
    void update(Student student);
    void deleteById(int id);
    List<Student> searchByName(String name);
}