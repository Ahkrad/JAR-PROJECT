package app.util;

public class DepositUI {
    
    public void showDepositHeaderUI() {
        
        System.out.print("""
        ╔════════════════════════════════════════════════╗
        ║                    DEPOSIT                     ║
        ╚════════════════════════════════════════════════╝
        """);
    }

    public void showDepositSuccessHeaderUI() {
        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.println("│               DEPOSIT SUCCESSFUL              │");
        System.out.println("└───────────────────────────────────────────────┘");
    }

     public void showAccountInfoUI(String accountNumber, double accountBalance) {
        System.out.print("\n┌────────────────────────────────────────────────┐\n");
        System.out.printf("│ %-18s: %-26s │%n", "Account Number", accountNumber);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "Account Balance", accountBalance);
        System.out.println("└────────────────────────────────────────────────┘\n");
    }

    public void showDepositAccountSuccessInfoUI(String accountNumber, double depositAmount, double newBalance) {
        System.out.print("\n┌────────────────────────────────────────────────┐\n");
        System.out.printf("│ %-18s: %-26s │%n", "Account Number", accountNumber);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "Amount Deposited", depositAmount);
        System.out.printf("│ %-18s: ₱%-25.2f │%n", "New Balance", newBalance);
        System.out.println("└────────────────────────────────────────────────┘\n");
    }

    public void showDepositAccountNotFoundHeaderUI() {
        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.println("│               ACCOUNT NOT FOUND               │");
        System.out.println("└───────────────────────────────────────────────┘");
    }
}
