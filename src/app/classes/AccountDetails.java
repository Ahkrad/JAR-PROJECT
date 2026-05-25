package app.classes;

import app.util.*;
import java.util.Scanner;

public class AccountDetails {
    
    public void showAccountDetails(Scanner sc, Screen scrn) {

        Account foundAccount = null;

        while (foundAccount == null) {
            scrn.clearScreen();
            System.out.println("""
            ╔═════════════════════════════════════════╗
            ║             ACCOUNT DETAILS             ║
            ╚═════════════════════════════════════════╝
            """);
            System.out.print("  Account Number: ");
            String accountNumber = sc.nextLine();

            foundAccount = AccountRepository.findByNumber(accountNumber);

            if (foundAccount == null) {
                scrn.clearScreen();
                System.out.println("""
                ╔═════════════════════════════════════════╗
                ║             ACCOUNT DETAILS             ║
                ╚═════════════════════════════════════════╝
                """);
                System.out.print("  Account not found. Please try again.\n");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        scrn.clearScreen();
        System.out.println("""
        ╔═════════════════════════════════════════╗
        ║             ACCOUNT DETAILS             ║ 
        ╚═════════════════════════════════════════╝
        """);
        System.out.println("────────────────────────────────────────");
        System.out.println("Account Number  : " + foundAccount.getAccountNumber());
        System.out.println("Account Name    : " + foundAccount.getAccountName());
        System.out.println("Sex             : " + foundAccount.getAccountSex());
        System.out.println("Age             : " + foundAccount.getAccountAge());
        System.out.println("Email           : " + foundAccount.getAccountEmail());
        System.out.println("Account Type    : " + foundAccount.getAccountType());
        System.out.println("Balance         : P" + foundAccount.getAccountBalance());
        System.out.println("────────────────────────────────────────");
    }
}