package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.course;
import com.example.demo.entity.creditcard;
import com.example.demo.entity.student;
import com.example.demo.repository.creditcardRepository;

@Service
public class creditcardService {
    
    @Autowired
    private creditcardRepository repo;

    public List<creditcard> getAllCreditcard() {
        return repo.findAll();
    }

    public creditcard addCreditcard(creditcard obj) {
        obj.setId(null);
        return repo.save(obj);
    }

    public creditcard getCreditcardById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteCreditcard(int id) {
        repo.deleteById(id);
    }

    public boolean existsByStudentAndCourse(student s, course c) {
        return repo.existsByObjStudentAndObjCourse(s, c);
    }

}
