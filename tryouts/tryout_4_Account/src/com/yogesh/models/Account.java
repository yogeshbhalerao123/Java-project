package com.yogesh.models;

public class Account {
    private String acType;
    private double balance;

    // Default Constructor
    public Account() {}

    // Parameterized Constructor
    public Account(String acType, double balance) {
        this.acType = acType;
        this.balance = balance;
    }

    // Setters and Getters
    public void setAcType(String acType) {
        this.acType = acType;
    }

    public String getActype() { // Kept name as per image typo 'getActype'
        return acType;
    }

    public double getBalance() {
        return balance;
    }

    // Logic methods
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        }
    }

    public void printAccountInfo() {
        System.out.println("--- Account Info ---");
        System.out.println("Account Type: " + acType);
        System.out.println("Current Balance: $" + balance);
    }
}
