package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class student extends user {

    private Integer level;

    public student() {}

    public student(String name, String email, String username,
                   String password, Integer level) {
        super(name, email, username, password);
        this.level = level;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    @Override
    public void signUp() {
        System.out.println("Student " + this.getName() + " berhasil signup dengan level: " + level);
    }

    @Override
    public String getRole() {
        return "student";
    }
}
