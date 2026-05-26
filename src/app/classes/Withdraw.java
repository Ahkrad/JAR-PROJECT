package app.classes;

import java.util.InputMismatchException;
import java.util.Scanner;
import app.util.*;

public class Withdraw {

    WithdrawUI withdrawUI = new WithdrawUI();
    PinAuthenticator pinAuthenticator = new PinAuthenticator();
    
    public void withdrawBalance(Scanner sc, Screen scrn) {
        
        scrn.clearScreen();
        withdrawUI.showWithdrawHeaderUI();

        System.out.print("\n  Account Number: ");
        String accountNumber = sc.nextLine();

        Account foundAccount = AccountRepository.findByNumber(accountNumber);

        if (foundAccount != null) {
            if (!pinAuthenticator.authenticate(sc, scrn, foundAccount, withdrawUI::showWithdrawHeaderUI)) return;

            double withdrawAmount;

            while (true) {
                scrn.clearScreen();
                withdrawUI.showWithdrawHeaderUI();
                withdrawUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());
                
                System.out.print("  Withdraw Amount: ");

                try {
                    withdrawAmount = sc.nextDouble();
                    sc.nextLine();

                    if (withdrawAmount <= 0) {
                        scrn.clearScreen();
                        withdrawUI.showWithdrawHeaderUI();
                        withdrawUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());

                        System.out.print("  Please enter a valid amount.\n");
                        try {
                            Thread.sleep(1000);
                        } catch(InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }

                    } else if (withdrawAmount > foundAccount.getAccountBalance()) {
                        scrn.clearScreen();
                        withdrawUI.showWithdrawHeaderUI();
                        withdrawUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());


                        System.out.print("  Insufficient balance. Please enter a lower amount.\n");
                        try {
                            Thread.sleep(1000);
                        } catch(InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }
                    } else {
                        break;
                    }
                } catch(InputMismatchException e) {
                    scrn.clearScreen();
                    withdrawUI.showWithdrawHeaderUI();
                    withdrawUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());

                    System.out.print("  Please enter a valid amount.");

                    try {
                        Thread.sleep(1000);
                    } catch(InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                    sc.nextLine();
                }
            }

            foundAccount.withdraw(withdrawAmount);
            AccountRepository.updateAccount(foundAccount);

            withdrawUI.showWithdrawSuccessHeaderUI();
            withdrawUI.showWithdrawAccountSuccessInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountName(), withdrawAmount, foundAccount.getAccountBalance());

            AccountRepository.updateAccount(foundAccount);
        } else {
            withdrawUI.showWithdrawAccountNotFoundHeaderUI();
        }
    }
}