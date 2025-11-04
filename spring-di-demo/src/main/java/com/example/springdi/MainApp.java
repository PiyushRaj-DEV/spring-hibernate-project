package com.example.springdi;
import com.example.springdi.config.AppConfig;
import com.example.springdi.model.Student;
import com.example.springdi.repository.StudentRepository;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentRepository repo = context.getBean(StudentRepository.class);
        
        Student s1 = new Student(1, "Rajesh Kumar", "rajesh@example.com");
        repo.save(s1);
        System.out.println("Part A: Spring DI Demo - Completed");
    }
}
