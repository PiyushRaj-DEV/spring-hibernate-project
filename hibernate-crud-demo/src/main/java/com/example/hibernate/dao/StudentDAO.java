package com.example.hibernate.dao;
import com.example.hibernate.entity.Student;
import java.util.List;

public interface StudentDAO {
    void saveStudent(Student student);
    Student getStudentById(Long id);
    List<Student> getAllStudents();
    void updateStudent(Student student);
    void deleteStudent(Long id);
}
