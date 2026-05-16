package com.yogesh.test;

import com.yogesh.services.AccountService;

public class AccountTest {
    public static void main(String[] args) {
        // Initialize the service
        AccountService service = new AccountService();

        // 1. Create an account
        service.createAccount("Savings", 1000.0);

        // 2. Deposit money
        service.depositAmount(500.0);

        // 3. Withdraw money
        service.withdrawAmount(200.0);

        // 4. Print details
        service.printAccountDetails();

        // 5. Test insufficient funds
        System.out.println("\nTesting over-withdrawal:");
        service.withdrawAmount(2000.0);
    }
}
