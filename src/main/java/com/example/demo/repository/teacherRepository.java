package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.teacher;

public interface teacherRepository extends JpaRepository<teacher, Integer> {}
