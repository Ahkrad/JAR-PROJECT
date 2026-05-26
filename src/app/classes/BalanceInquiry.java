package app.classes;

import java.util.Scanner;
import app.util.*;

public class BalanceInquiry {

    BalanceInquiryUI balanceInquiryUI = new BalanceInquiryUI();
    PinAuthenticator pinAuthenticator = new PinAuthenticator();

    public void checkBalance(Scanner sc, Screen scrn) {
        
        scrn.clearScreen();
        balanceInquiryUI.showBalanceInquiryHeaderUI();

        if (AccountRepository.isEmpty()) {
            balanceInquiryUI.showNoAccountsUI();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
            return;
        }

        Account foundAccount = null;

        while (foundAccount == null) {
            scrn.clearScreen();
            balanceInquiryUI.showBalanceInquiryHeaderUI();

            System.out.print("  Account Number: ");
            String accountNumber = sc.nextLine();

            foundAccount = AccountRepository.findByNumber(accountNumber);

            if (foundAccount == null) {
                scrn.clearScreen();
                balanceInquiryUI.showBalanceInquiryHeaderUI();
                balanceInquiryUI.showAccountNotFoundUI();

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (!pinAuthenticator.authenticate(sc, scrn, foundAccount, balanceInquiryUI::showBalanceInquiryHeaderUI)) return;

        scrn.clearScreen();
        balanceInquiryUI.showBalanceInquiryHeaderUI();
        balanceInquiryUI.showBalanceInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountName(), foundAccount.getAccountBalance());
    }
}