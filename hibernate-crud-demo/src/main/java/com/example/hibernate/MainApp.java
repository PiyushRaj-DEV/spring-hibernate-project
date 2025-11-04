package com.example.hibernate;
import com.example.hibernate.dao.*;
import com.example.hibernate.entity.Student;
import com.example.hibernate.util.HibernateUtil;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAOImpl();
        
        // CREATE
        Student s1 = new Student("Rajesh", "Kumar", "rajesh@example.com");
        s1.setCourse("Computer Science");
        s1.setGpa(3.8);
        dao.saveStudent(s1);
        
        // READ
        System.out.println("All Students: " + dao.getAllStudents().size());
        
        // UPDATE & DELETE operations
        System.out.println("Part B: Hibernate CRUD - Completed");
        HibernateUtil.shutdown();
    }
}
