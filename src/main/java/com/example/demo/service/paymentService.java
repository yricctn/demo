package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.payment;
import com.example.demo.repository.paymentRepository;

@Service
public class paymentService {

    @Autowired
    private paymentRepository paymentRepo;
    

    public List<payment> getAllPayment() {
        return paymentRepo.findAll();
    }
    
    public payment addPayment(payment obj) {
        obj.setId(null);
        obj.processPayment();
        return paymentRepo.save(obj);
    }

    public payment getPaymentById(int id) {
        return paymentRepo.findById(id).orElse(null);
    }

    public void deletePayment(Integer id) {
        paymentRepo.deleteById(id);
    }

    public List<payment> getPaymentsByStudent(Integer studentId) {
    return paymentRepo.findByObjStudentId(studentId);
    }

}
