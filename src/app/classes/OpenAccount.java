package app.classes;

import java.util.InputMismatchException;
import java.util.Scanner;
import app.util.Screen;

public class OpenAccount {
    
    public void openAccount(Scanner sc, Screen scrn) {

        scrn.clearScreen();

        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║                  OPEN ACCOUNT                  ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        
        System.out.print("\n  Full Name: ");
        String accountName = sc.nextLine();
        System.out.print("  Sex: ");
        String accountSex = sc.nextLine();
        
        int accountAge;
        while (true) {
            try {
                System.out.print("  Age: ");
                accountAge = sc.nextInt();
                sc.nextLine();
                if (accountAge <= 0) {
                    System.out.println("Age must be a positive number. \n");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid age. Enter a number.");
                sc.nextLine();
            } 
        }

        System.out.print("  Account Email: ");
        String accountEmail = sc.nextLine();
        System.out.print("  Account Type (Savings/Current): ");
        String accountType = sc.nextLine();
        System.out.print("  Account PIN: ");
        String accountPin = sc.nextLine();

        String accountNumber = AccountRepository.generateAccountNumber();
        Account newAccount = new Account(accountNumber, accountName, accountSex, accountAge, accountEmail, accountType, accountPin, 5000);

        AccountRepository.addAccount(newAccount);

        scrn.clearScreen();

        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║         Account Created Successfully           ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.print("\n─────────────────────────────────────────────────\n");
        System.out.printf("%-18s: %s%n",  "Account Number", accountNumber);
        System.out.printf("%-18s: %s%n",  "Account Name",   accountName);
        System.out.printf("%-18s: ₱%.2f%n", "Balance",      5000.0);
        System.out.println("─────────────────────────────────────────────────");

    }
}
