package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "offline_course")
@PrimaryKeyJoinColumn(name = "idcourse")
@DiscriminatorValue("offline")
public class offline extends course {

    private String room;

    public offline() {}

    public offline(String namecourse, double price, String room, teacher objTeacher) {
        super(namecourse, price, objTeacher);
        this.room = room;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }
}
