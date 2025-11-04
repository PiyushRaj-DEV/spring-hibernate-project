package com.example.springdi.repository;
import com.example.springdi.model.Student;
import com.example.springdi.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class StudentRepositoryImpl implements StudentRepository {
    private Map<Integer, Student> database = new HashMap<>();
    private final MessageService messageService;
    
    @Autowired
    public StudentRepositoryImpl(MessageService messageService) {
        this.messageService = messageService;
    }
    
    @Override
    public void save(Student student) {
        database.put(student.getId(), student);
        messageService.sendMessage("Registered", student.getEmail());
    }
    
    @Override
    public Student findById(int id) { return database.get(id); }
    
    @Override
    public List<Student> findAll() { return new ArrayList<>(database.values()); }
}
