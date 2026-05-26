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

        System.out.println("┌───────────────────────────────────────────────┐");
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
