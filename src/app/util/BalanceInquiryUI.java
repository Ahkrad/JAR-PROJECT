package app.util;

public class BalanceInquiryUI {

    public void showBalanceInquiryHeaderUI() {
        System.out.print("""
        ╔════════════════════════════════════════════════╗
        ║                 CHECK BALANCE                  ║
        ╚════════════════════════════════════════════════╝
        \n""");
    }

    public void showAccountNotFoundUI() {
        System.out.print("  Account not found. Please try again.\n");
    }

    public void showBalanceInfoUI(String accountNumber, String accountName, double accountBalance) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ %-18s: %-25s │%n", "Account Number", accountNumber);
        System.out.printf("│ %-18s: %-25s │%n", "Account Name",   accountName);
        System.out.printf("│ %-18s: ₱%-24.2f │%n", "Account Balance", accountBalance);
        System.out.println("└───────────────────────────────────────────────┘");
    }

    public void showNoAccountsUI() {
        System.out.print("  No accounts available.\n");
    }
}