package app.classes;

import java.util.InputMismatchException;
import java.util.Scanner;
import app.util.*;

public class Deposit {

    DepositUI depositUI = new DepositUI();
    PinAuthenticator pinAuthenticator = new PinAuthenticator();
    
    public void depositBalance(Scanner sc, Screen scrn) {
        
        scrn.clearScreen();
        depositUI.showDepositHeaderUI();

        System.out.print("\n  Account Number: ");
        String accountNumber = sc.nextLine();

        Account foundAccount = AccountRepository.findByNumber(accountNumber);

        if (foundAccount != null) {
            if (!pinAuthenticator.authenticate(sc, scrn, foundAccount, depositUI::showDepositHeaderUI)) return;

            double depositAmount;

            while (true) {
                scrn.clearScreen();

                depositUI.showDepositHeaderUI();

                depositUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());
                
                System.out.print("  Deposit Amount: ");

                try {
                    depositAmount = sc.nextDouble();
                    
                    sc.nextLine();

                    if (depositAmount <= 0) {
                        scrn.clearScreen();

                        depositUI.showDepositHeaderUI();

                        depositUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());

                        System.out.print("  Please enter valid amount.");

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
                    
                    depositUI.showDepositHeaderUI();

                    depositUI.showAccountInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountBalance());

                    System.out.print("  Please enter valid amount.");

                    try {
                        Thread.sleep(1000);
                    } catch(InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                    sc.nextLine();
                }
            }

            foundAccount.deposit(depositAmount);
            AccountRepository.updateAccount(foundAccount);
            
            depositUI.showDepositSuccessHeaderUI();
            
            depositUI.showDepositAccountSuccessInfoUI(foundAccount.getAccountNumber(), depositAmount, foundAccount.getAccountBalance());

            AccountRepository.updateAccount(foundAccount);
        } else {
            depositUI.showDepositAccountNotFoundHeaderUI();
        }
    }
}
