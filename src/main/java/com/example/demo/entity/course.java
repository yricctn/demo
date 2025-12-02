package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "course_type")
public abstract class course {

    @ManyToOne
    @JoinColumn(name = "teacher_id", referencedColumnName = "id")
    private teacher objTeacher;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idcourse;

    private String namecourse;
    private double price;

    public course() {}

    public course(String namecourse, double price, teacher objTeacher ) {
        this.namecourse = namecourse;
        this.price = price;
        this.objTeacher = objTeacher;
    }

    @Transient
    public String getType() {
        return this instanceof offline ? "offline" : "online";
    }

    public Integer getIdcourse() {
        return idcourse;
    }

    public String getNamecourse() {
        return namecourse;
    }

    public void setNamecourse(String namecourse) {
        this.namecourse = namecourse;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public teacher getObjTeacher() {
        return objTeacher;
    }
    public void setObjTeacher(teacher objTeacher) {
        this.objTeacher = objTeacher;
    }
}
