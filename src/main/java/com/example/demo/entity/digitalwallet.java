package com.example.demo.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "digitalwallet")
public class digitalwallet extends payment {
    
    @NotNull
    private String walletId;

    @NotNull
    private String walletProvider;

    public digitalwallet() {}

    public digitalwallet(double amount, Date paymentDate, course objCourse, student objStudent, String walletId, String walletProvider) {
        super(amount, paymentDate, objCourse, objStudent);
        this.walletId = walletId;
        this.walletProvider = walletProvider;
    }

    // SETTERS & GETTERS
    public void setWalletId(String walletId) {this.walletId = walletId;}
    public String getWalletId() {return walletId;}

    public void setWalletProvider(String walletProvider) {this.walletProvider = walletProvider;}
    public String getWalletProvider() {return walletProvider;}

    @Override
    public String getPaymentMethod() {
        return "Digital Wallet";
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing Digital Wallet Payment of " + getAmount() +
                " using Wallet ID " + walletId + " (" + walletProvider + ")");
    }

    @Override
    public String toString() {
        return super.toString() + ", WalletID: " + walletId + ", Provider: " + walletProvider;
    }
}
