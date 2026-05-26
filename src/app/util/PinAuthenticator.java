package app.util;

import app.classes.Account;
import java.util.Scanner;

public class PinAuthenticator {

    public boolean authenticate(Scanner sc, Screen scrn, Account account, Runnable showHeader) {

        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {

            scrn.clearScreen();
            showHeader.run();

            System.out.printf("  Account Number: %s%n", account.getAccountNumber());
            System.out.print("  Pin: ");
            String inputPin = sc.nextLine();

            if (!inputPin.equals(account.getAccountPin())) {
                attempts++;

                scrn.clearScreen();
                showHeader.run();

                System.out.printf("  Account Number: %s%n", account.getAccountNumber());

                if (attempts >= maxAttempts) {
                    System.out.print("  Too many incorrect attempts. Access denied.");
                } else {
                    System.out.printf("  Invalid Pin! %d attempt(s) remaining.", maxAttempts - attempts);
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }

            } else {
                return true;
            }
        }

        return false;
    }
}