package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.course;

public interface courseRepository extends JpaRepository<course, Integer> {
    List<course> findByObjTeacherId(Integer teacherId);
}
