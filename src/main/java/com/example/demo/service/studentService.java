package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.student;
import com.example.demo.repository.studentRepository;

@Service
public class studentService {

    @Autowired
    private studentRepository repo;

    public List<student> getAllStudent() {
        return repo.findAll();
    }

    public student addStudent(student obj) {
        obj.setId(null);
        return repo.save(obj);
    }

    public student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public student updateStudent(int id, student obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}
