package app.util;

import java.util.ArrayList;
import app.classes.*;

public class ShowMenu {

    public void showMenu() {
        
        ArrayList<Account> accounts = AccountRepository.load();

        System.out.print("""
        ╔════════════════════════════════════════════════╗
        ║            BANK MANAGEMENT SYSTEM              ║
        ╚════════════════════════════════════════════════╝    
        """);
        System.out.println();
        System.out.println("    Logged in as: Jemuel");
        System.out.println();

        // TABLE HEADER
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ %-12s │ %-15s │ %-12s │%n", "Account No", "Name", "Balance");
        System.out.println("─────────────────────────────────────────────────");

        if (accounts.isEmpty()) {
            System.out.println("|              No accounts found.               |");
        } else {
            for (Account acc : accounts) {
                Account found = AccountRepository.findByNumber(acc.getAccountNumber());

                if (found != null) {
                    System.out.printf("│ %-12s │ %-15s │ P%-11.2f │%n", found.getAccountNumber(), found.getAccountName(), found.getAccountBalance());
                }
            }
        }

        System.out.println("└───────────────────────────────────────────────┘\n");

        System.out.print("""
            [1] Open Account
            [2] Balance Inquiry
            [3] Deposit
            [4] Withdraw
            [5] Account Details
            [6] Logout
            [7] Exit\n
        """);
        
        System.out.print("Choose options (1-7): ");
    }
}
