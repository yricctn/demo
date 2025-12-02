package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.teacher;
import com.example.demo.repository.teacherRepository;

@Service
public class teacherService {

    @Autowired
    private teacherRepository repo;

    public List<teacher> getAllTeacher() {
        return repo.findAll();
    }

    public teacher addTeacher(teacher obj) {
        obj.setId(null);
        return repo.save(obj);
    }

    public teacher getTeacherById(int id) {
        return repo.findById(id).orElse(null);
    }

    public teacher updateTeacher(int id, teacher obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void deleteTeacher(int id) {
        repo.deleteById(id);
    }
}
