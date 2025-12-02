package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.payment;

public interface paymentRepository extends JpaRepository<payment, Integer> {
    List<payment> findByObjStudentId(Integer studentId);
}
