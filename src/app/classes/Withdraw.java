package app.classes;

import java.util.InputMismatchException;
import java.util.Scanner;
import app.util.Screen;

public class Withdraw {
    
    public void withdrawBalance(Scanner sc, Screen scrn) {

        scrn.clearScreen();

        System.out.print("""
        ╔═════════════════════════════════════════════════╗
        ║                    WITHDRAW                     ║
        ╚═════════════════════════════════════════════════╝
        """);

        System.out.print("\n    Account Number: ");
        String accountNumber = sc.nextLine();

        Account foundAccount = AccountRepository.findByNumber(accountNumber);

        if (foundAccount != null) {
            double depositAmount;

            while (true) {
                scrn.clearScreen();
                System.out.print("""
                ╔═════════════════════════════════════════════════╗
                ║                    WITHDRAW                     ║
                ╚═════════════════════════════════════════════════╝
                """);
                System.out.print("\n┌────────────────────────────────────────────────┐\n");
                System.out.printf("│ %-18s: %-26s │%n", "Account Number", foundAccount.getAccountNumber());
                System.out.printf("│ %-18s: P%-25.2f │%n", "Account Balance", foundAccount.getAccountBalance());
                System.out.println("└────────────────────────────────────────────────┘\n");
                
                System.out.print("  Withdraw Amount: ");

                try {
                    depositAmount = sc.nextDouble();
                    sc.nextLine();

                    if (depositAmount <= 0) {
                        scrn.clearScreen();
                        System.out.print("""
                        ╔═════════════════════════════════════════════════╗
                        ║                    WITHDRAW                     ║
                        ╚═════════════════════════════════════════════════╝
                        """);
                        System.out.print("\n┌────────────────────────────────────────────────┐\n");
                        System.out.printf("│ %-18s: %-26s │%n", "Account Number", foundAccount.getAccountNumber());
                        System.out.printf("│ %-18s: P%-25.2f │%n", "Account Balance", foundAccount.getAccountBalance());
                        System.out.println("└────────────────────────────────────────────────┘\n");

                        System.out.print("  Please enter a valid amount.\n");
                        try {
                            Thread.sleep(1000);
                        } catch(InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }

                    } else if (depositAmount > foundAccount.getAccountBalance()) {
                        scrn.clearScreen();
                        System.out.print("""
                        ╔═════════════════════════════════════════════════╗
                        ║                    WITHDRAW                     ║
                        ╚═════════════════════════════════════════════════╝
                        """);
                        System.out.print("\n┌────────────────────────────────────────────────┐\n");
                        System.out.printf("│ %-18s: %-26s │%n", "Account Number", foundAccount.getAccountNumber());
                        System.out.printf("│ %-18s: P%-25.2f │%n", "Account Balance", foundAccount.getAccountBalance());
                        System.out.println("└────────────────────────────────────────────────┘\n");

                        System.out.print("  Insufficient balance. Please enter a lower amount.\n");
                        try {
                            Thread.sleep(1000);
                        } catch(InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }
                    } else {
                        break;
                    }
                } catch(InputMismatchException e) {
                    scrn.clearScreen();
                    System.out.print("""
                    ╔═════════════════════════════════════════════════╗
                    ║                    WITHDRAW                     ║
                    ╚═════════════════════════════════════════════════╝
                    """);
                    System.out.print("\n┌────────────────────────────────────────────────┐\n");
                    System.out.printf("│ %-18s: %-26s │%n", "Account Number", foundAccount.getAccountNumber());
                    System.out.printf("│ %-18s: P%-25.2f │%n", "Account Balance", foundAccount.getAccountBalance());
                    System.out.println("└────────────────────────────────────────────────┘\n");

                    System.out.print("  Please enter a valid amount.");

                    try {
                        Thread.sleep(1000);
                    } catch(InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                    sc.nextLine();
                }
            }

            foundAccount.withdraw(depositAmount);
            AccountRepository.updateAccount(foundAccount);
            
            System.out.println("\n┌────────────────────────────────────────────────┐");
            System.out.println("│               WITHDRAW SUCCESSFUL              │");
            System.out.println("└────────────────────────────────────────────────┘");
            System.out.print("\n┌────────────────────────────────────────────────┐\n");
            System.out.printf("│ %-18s: %-26s │%n", "Account Number", foundAccount.getAccountNumber());
            System.out.printf("│ %-18s: %-26s │%n", "Account Name",   foundAccount.getAccountName());
            System.out.printf("│ %-18s: P%-25.2f │%n", "Account Balance", foundAccount.getAccountBalance());
            System.out.println("└────────────────────────────────────────────────┘");
            AccountRepository.updateAccount(foundAccount);
        } else {
            System.out.println("\n┌────────────────────────────────────────────────┐");
            System.out.println("│               ACCOUNT NOT FOUND                │");
            System.out.println("└────────────────────────────────────────────────┘");
        }
    }
}