package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.course;
import com.example.demo.entity.digitalwallet;
import com.example.demo.entity.student;
import com.example.demo.repository.digitalwalletRepository;

@Service
public class digitalwalletService {
    
    @Autowired
    private digitalwalletRepository repo;

    public List<digitalwallet> getAllDigitalwallet() {
        return repo.findAll();
    }

    public digitalwallet addDigitalwallet(digitalwallet obj) {
        obj.setId(null);
        return repo.save(obj);
    }

    public digitalwallet getDigitalwalletById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteDigitalwallet(int id) {
        repo.deleteById(id);
    }

    public boolean existsByStudentAndCourse(student s, course c) {
        return repo.existsByObjStudentAndObjCourse(s, c);
    }
    
}
