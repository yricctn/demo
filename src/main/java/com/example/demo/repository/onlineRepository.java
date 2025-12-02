package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.online;
import com.example.demo.entity.teacher;

public interface onlineRepository extends JpaRepository<online, Integer> {
    List<online> findByObjTeacher(teacher objTeacher);
}
