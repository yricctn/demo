package com.example.demo.service;

import com.example.demo.repository.courseRepository;
import com.example.demo.entity.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class courseService {

    @Autowired
    private courseRepository courseRepo;

    public List<course> getAllcourses() {
        return courseRepo.findAll();
    }

    public course getcourseById(Integer id) {
        return courseRepo.findById(id).orElse(null);
    }

    public course savecourse(course course) {
        return courseRepo.save(course);
    }

    public boolean deletecourse(Integer id) {
        if (!courseRepo.existsById(id)) return false;
        courseRepo.deleteById(id);
        return true;
    }
}
