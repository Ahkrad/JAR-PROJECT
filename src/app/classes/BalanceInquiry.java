package app.classes;

import java.util.Scanner;
import app.util.Screen;

public class BalanceInquiry {
    
    public void checkBalance(Scanner sc, Screen scrn) {

        Account foundAccount = null;

        while (foundAccount == null) {
            scrn.clearScreen();
            System.out.print("""
            ╔════════════════════════════════════════════════╗
            ║                 CHECK BALANCE                  ║
            ╚════════════════════════════════════════════════╝
            \n""");
            System.out.print("  Account Number: ");
            String accountNumber = sc.nextLine();

            foundAccount = AccountRepository.findByNumber(accountNumber);

            if (foundAccount == null) {
                scrn.clearScreen();
                System.out.print("""
                ╔════════════════════════════════════════════════╗
                ║                 CHECK BALANCE                  ║
                ╚════════════════════════════════════════════════╝
                \n""");
                System.out.print("  Account not found. Please try again.\n");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        scrn.clearScreen();
        System.out.print("""
        ╔════════════════════════════════════════════════╗
        ║                 CHECK BALANCE                  ║
        ╚════════════════════════════════════════════════╝
        """);
        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.printf("│ %-18s: %-25s │%n", "Account Number", foundAccount.getAccountNumber());
        System.out.printf("│ %-18s: %-25s │%n", "Account Name",   foundAccount.getAccountName());
        System.out.printf("│ %-18s: P%-24.2f │%n", "Account Balance", foundAccount.getAccountBalance());
        System.out.println("└───────────────────────────────────────────────┘");
    }
}
