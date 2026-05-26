package app.util;

public class AccountDetailsUI {

    public void showAccountDetailsHeaderUI() {
        System.out.println("""
        ╔═════════════════════════════════════════╗
        ║             ACCOUNT DETAILS             ║
        ╚═════════════════════════════════════════╝
        """);
    }

    public void showAccountNotFoundUI() {
        System.out.print("  Account not found. Please try again.\n");
    }

    public void showAccountDetailsInfoUI(String accountNumber, String accountName, String sex, int age, String email, String accountType, double balance) {
        System.out.println("────────────────────────────────────────");
        System.out.println("Account Number  : " + accountNumber);
        System.out.println("Account Name    : " + accountName);
        System.out.println("Sex             : " + sex);
        System.out.println("Age             : " + age);
        System.out.println("Email           : " + email);
        System.out.println("Account Type    : " + accountType);
        System.out.printf ("Balance         : ₱%.2f%n", balance);
        System.out.println("────────────────────────────────────────");
    }

    public void showNoAccountsUI() {
        System.out.print("  No accounts available.\n");
    }
}