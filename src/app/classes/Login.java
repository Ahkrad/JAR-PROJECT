package app.classes;

import java.util.Scanner;
import app.util.*;

public class Login {

    private final String userName = "Jemuel";
    private final String userPin = "6060";

    public void promptLogin(Scanner sc, Screen scrn) {
        
        ProcessAnimation playAnimation = new ProcessAnimation();

        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            scrn.clearScreen();

            System.out.println("""
            ╔══════════════════════════════════════╗
            ║            EMPLOYEE LOGIN            ║
            ╚══════════════════════════════════════╝
            """);

            System.out.print("  Username: ");
            String inputUsername = sc.nextLine();

            System.out.print("  PIN: ");
            String inputPin = sc.nextLine();

            if (userName.equals(inputUsername) && userPin.equals(inputPin)) {
                System.out.println();
                playAnimation.loginProcessAnimation("Loading", scrn);
                scrn.clearScreen();
                break;
            } else {
                attempts++;
                int remaining = maxAttempts - attempts;
                scrn.clearScreen();
                System.out.println("""
                ╔══════════════════════════════════════╗
                ║            LOG-IN INVALID            ║
                ╚══════════════════════════════════════╝
                """);
                System.out.println("Attempts remaining: " + remaining);

                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                if (remaining > 0) {
                    System.out.println("Attempts remaining: " + remaining);
                    scrn.clearScreen();
                } else {
                    System.out.print("Too many failed attempts, \n");
                    playAnimation.loginProcessAnimation("Exiting", scrn);
                    System.exit(0);
                }
            }   
        }
    }
}
