package com.example.springdi.repository;
import com.example.springdi.model.Student;
import java.util.List;

public interface StudentRepository {
    void save(Student student);
    Student findById(int id);
    List<Student> findAll();
}
