package com.example.demo.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "creditcard")
public class creditcard extends payment {
    
    @NotNull
    private String cardNumber;

    @NotNull
    private String cardHolderName;

    public creditcard() {}

    public creditcard(double amount, Date paymentDate, course objCourse, student objStudent, String cardNumber, String cardHolderName) {
        super(amount, paymentDate, objCourse, objStudent);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    // SETTERS & GETTERS
    public void setCardNumber(String cardNumber) {this.cardNumber = cardNumber;}
    public String getCardNumber() {return cardNumber;}

    public void setCardHolderName(String cardHolderName) {this.cardHolderName = cardHolderName;}
    public String getCardHolderName() {return cardHolderName;}

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card Payment of " + getAmount() +
                " by " + cardHolderName + " using card " + cardNumber);
    }

    @Override
    public String toString() {
        return super.toString() + ", CardHolder: " + cardHolderName + ", CardNumber: " + cardNumber;
    }
}
