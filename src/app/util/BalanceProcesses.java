package app.util;

import app.classes.Account;

public class BalanceProcesses {

    public void deposit(Account account, double amount) {

        if (amount > 0 ) {
            account.deposit(amount);
            System.out.println("Deposited: " + amount);
            System.out.println("New Balance: " + account.getAccountBalance());
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }

    public void withdraw(Account account, double amount) {
        
        if (amount > 0 && amount <= account.getAccountBalance()) {
            account.withdraw(amount);
        } else if (amount > account.getAccountBalance()) {
            System.out.println("Insufficient Balance.");
        } else {
            System.out.print("Withdrawal amount must be positive.");
        }
    }
}
