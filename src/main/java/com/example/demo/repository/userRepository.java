package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.user;

public interface userRepository extends JpaRepository<user, Integer> {
    user findByUsername(String username);
}
