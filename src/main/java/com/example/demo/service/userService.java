package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.user;
import com.example.demo.repository.userRepository;

@Service
public class userService {

    @Autowired
    private userRepository userRepo;

    public List<user> getAllUser() {
        return userRepo.findAll();
    }

    public user addUser(user obj) {
        obj.setId(null);
        return userRepo.save(obj);
    }

    public user getUserById(int id) {
        return userRepo.findById(id).orElse(null);
    }

    public user updateUser(int id, user obj) {
        obj.setId(id);
        return userRepo.save(obj);
    }

    public void deleteUser(int id) {
        userRepo.deleteById(id);
    }

    public user findByUsername(String username) {
        return userRepo.findByUsername(username);
    }
}
