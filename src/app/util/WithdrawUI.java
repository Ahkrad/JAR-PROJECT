package app.util;

public class WithdrawUI {

    public void showWithdrawHeaderUI() {
        
        System.out.print("""
        ╔═════════════════════════════════════════════════╗
        ║                    WITHDRAW                     ║
        ╚═════════════════════════════════════════════════╝
        """);
    }

    public void showWithdrawSuccessHeaderUI() {
        System.out.println("\n┌────────────────────────────────────────────────┐");
        System.out.println("│               WITHDRAW SUCCESSFUL              │");
        System.out.println("└────────────────────────────────────────────────┘");
    }

    public void showAccountInfoUI(String accountNumber, double accountBalance) {
        System.out.print("\n┌────────────────────────────────────────────────┐\n");
        System.out.printf("│ %-18s: %-26s │%n", "Account Number", accountNumber);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "Account Balance", accountBalance);
        System.out.println("└────────────────────────────────────────────────┘\n");
    }

    public void showWithdrawAccountSuccessInfoUI(String accountNumber, String accountName, double withdrawAmount, double newBalance) {
        System.out.print("\n┌────────────────────────────────────────────────┐\n");
        System.out.printf("│ %-18s: %-26s │%n", "Account Number", accountNumber);
        System.out.printf("│ %-18s: %-26s │%n", "Account Name",   accountName);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "Amount Withdrawn", withdrawAmount);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "New Balance", newBalance);
        System.out.println("└────────────────────────────────────────────────┘\n");
    }

    public void showWithdrawAccountNotFoundHeaderUI() {
        System.out.println("\n┌────────────────────────────────────────────────┐");
        System.out.println("│               ACCOUNT NOT FOUND                │");
        System.out.println("└────────────────────────────────────────────────┘");
    }
}