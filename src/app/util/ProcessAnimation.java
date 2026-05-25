package app.util;

import java.util.ArrayList;
import app.classes.Account;
import app.classes.AccountRepository;

public class ProcessAnimation {

    public void loginProcessAnimation(String message, Screen scrn) {
        scrn.clearScreen();

        System.out.println("""
        ╔══════════════════════════════════════╗
        ║            EMPLOYEE LOGIN            ║
        ╚══════════════════════════════════════╝
            """);
        System.out.println();

        for (int i = 0; i <= 100; i += 5) {
            int filled = i / 5;
            String bar = "█".repeat(filled) + "-".repeat(20 - filled);

            System.out.printf("\r%-13s [%s] %d%%", message, bar, i);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void menuProcessAnimation(String message, Screen scrn) {

        scrn.clearScreen();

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
            System.out.println("│              No accounts found.               │");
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

        for (int i = 0; i <= 100; i += 5) {
            int filled = i / 5;
            String bar = "█".repeat(filled) + "-".repeat(20 - filled);

            System.out.printf("\r%-13s [%s] %d%%", message, bar, i);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void exitProcessAnimation(Screen scrn) {

        String[] frames = {
            "S Y S T E M   L O G G I N G   O U T",
            "S y S t e M   L o G G i n G   O U t",
            "S y S t e M   l o G g i n G   O u t",
            "S y s t e M   l o g g i n G   O u t",
            "S y s t e M   l o g g i n g   o u t",
            "S y s t e m   l o g g i n g   o u t",
            "s y s t e m   l o g g i n g   o u t",
            ". . . . . . . . . . . . . . . . . . .",
            "          [ EXITING.  ]               ",
            "          [ EXITING.  ]               ",
            "          [ EXITING.. ]               ",
            "          [ EXITING.. ]               ",
            "          [ EXITING...]               ",
            "          [ EXITING...]               "
        };

        for (int i = 0; i < 14; i++) {
            System.out.print("\r" + frames[i % frames.length]);

            try {
                Thread.sleep(500);
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        scrn.clearScreen();
    }
}
