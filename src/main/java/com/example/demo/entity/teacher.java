package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher")
public class teacher extends user{

    private String expertise;

    public teacher() {}

    public teacher(String name, String email, String username,
                   String password, String expertise) {
        super(name, email, username, password);
        this.expertise = expertise;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    @Override
    public void signUp() {
        System.out.println("Teacher " + this.getName() + " berhasil signup dengan expertise: " + expertise);
    }
    @Override
    public String getRole() {
        return "teacher";
    }
}
