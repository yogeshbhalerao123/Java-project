package com.yogesh.services;

import com.yogesh.models.Account;

public class AccountService {
    private Account account;

    public void createAccount(String type, double initialBalance) {
        account = new Account(type, initialBalance);
        System.out.println("Account created successfully.");
    }

    public void withdrawAmount(double amount) {
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("No account found! Create one first.");
        }
    }

    public void depositAmount(double amount) {
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("No account found!");
        }
    }

    public void printAccountDetails() {
        if (account != null) {
            account.printAccountInfo();
        } else {
            System.out.println("No account details to display.");
        }
    }
}
