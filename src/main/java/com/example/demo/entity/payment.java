package com.example.demo.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "payment")
@Inheritance(strategy = InheritanceType.JOINED)

public abstract class payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private double amount;

    @NotNull
    @Temporal(TemporalType.TIMESTAMP)
    private Date paymentDate;

    @ManyToOne
    @JoinColumn(name = "course_id", referencedColumnName = "idcourse")
    private course objCourse;

    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "id")
    private student objStudent;

    public payment() {}

    public payment(double amount, Date paymentDate, course objCourse, student objStudent) {
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.objCourse = objCourse;
        this.objStudent = objStudent;
    }

    @PrePersist
    protected void onCreate() {
        this.paymentDate = new Date();
    }

    // GETTERS & SETTERS
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }

    public course getObjCourse() { return objCourse; }
    public void setObjCourse(course objCourse) { this.objCourse = objCourse; }

    public student getObjStudent() { return objStudent; }
    public void setObjStudent(student objStudent) { this.objStudent = objStudent; }

    @Transient
    public abstract String getPaymentMethod();

    public abstract void processPayment();

    @Override
    public String toString() {
        return "Amount: " + amount + ", Date: " + paymentDate;
    }
}
