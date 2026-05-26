package app.classes;

import app.util.*;
import java.util.Scanner;

public class AccountDetails {

    AccountDetailsUI accountDetailsUI = new AccountDetailsUI();
    PinAuthenticator pinAuthenticator = new PinAuthenticator();

    public void showAccountDetails(Scanner sc, Screen scrn) {

        scrn.clearScreen();
        accountDetailsUI.showAccountDetailsHeaderUI();

        if (AccountRepository.isEmpty()) {
            accountDetailsUI.showNoAccountsUI();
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
            accountDetailsUI.showAccountDetailsHeaderUI();

            System.out.print("  Account Number: ");
            String accountNumber = sc.nextLine();

            foundAccount = AccountRepository.findByNumber(accountNumber);

            if (foundAccount == null) {
                scrn.clearScreen();
                accountDetailsUI.showAccountDetailsHeaderUI();
                accountDetailsUI.showAccountNotFoundUI();

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (!pinAuthenticator.authenticate(sc, scrn, foundAccount, accountDetailsUI::showAccountDetailsHeaderUI)) return;

        scrn.clearScreen();
        accountDetailsUI.showAccountDetailsHeaderUI();
        accountDetailsUI.showAccountDetailsInfoUI(foundAccount.getAccountNumber(), foundAccount.getAccountName(), foundAccount.getAccountSex(), foundAccount.getAccountAge(), foundAccount.getAccountEmail(), foundAccount.getAccountType(), foundAccount.getAccountBalance()
        );
    }
}