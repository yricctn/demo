package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "online_course")
@PrimaryKeyJoinColumn(name = "idcourse")
@DiscriminatorValue("online")
public class online extends course {

    private String courseVid;

    public online() {}

    public online(String namecourse, double price, String courseVid, teacher objTeacher) {
        super(namecourse, price, objTeacher);
        this.courseVid = courseVid;
    }

    public String getCourseVid() {
        return courseVid;
    }

    public void setCourseVid(String courseVid) {
        this.courseVid = courseVid;
    }
}
