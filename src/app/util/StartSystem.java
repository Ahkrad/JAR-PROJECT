package app.util;

import app.classes.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StartSystem {

    Login login = new Login();
    BalanceInquiry balanceInquiry = new BalanceInquiry();
    Deposit deposit = new Deposit();
    Withdraw withdraw = new Withdraw();
	AccountDetails accountDetails = new AccountDetails();
	MenuUI menuUI = new MenuUI();
    Scanner sc = new Scanner(System.in);
    Screen scrn = new Screen();

    public void startSystem() throws InterruptedException {

		login.promptLogin(sc, scrn);
		mainSystem();
	}

    public void mainSystem() throws InterruptedException {

		ProcessAnimation processAnimation = new ProcessAnimation();
		OpenAccount openAccount = new OpenAccount();

		boolean isRunning = true;

		while (isRunning) {
			int choice = validateChoice(sc, scrn);
			System.out.println();
			processAnimation.menuProcessAnimation("Loading", scrn);

			switch (choice) {
				case 1 -> {
					openAccount.openAccount(sc, scrn);
					System.out.println();
					enterToContinue();
					scrn.clearScreen();
				}
				case 2 -> {
					balanceInquiry.checkBalance(sc, scrn);
					System.out.println();
					enterToContinue();
					scrn.clearScreen();
				}
				case 3 -> {
					deposit.depositBalance(sc, scrn);
					System.out.println();
					System.out.println();
					enterToContinue();
					scrn.clearScreen();
				}
				case 4 -> {
					withdraw.withdrawBalance(sc, scrn);
					System.out.println();
					System.out.println();
                    enterToContinue();
					scrn.clearScreen();
				}
				case 5 -> {
					accountDetails.showAccountDetails(sc, scrn);
					System.out.println();
					enterToContinue();
					scrn.clearScreen();
				}
				case 6 -> {
					scrn.clearScreen();
					processAnimation.logoutProcessAnimation("Loading", scrn);
					startSystem();
					return;
				}
				case 7 -> {
					scrn.clearScreen();
					processAnimation.exitProcessAnimation(scrn);
					isRunning = false;
				}
            }
		}
	}

    public void enterToContinue() {
        System.out.print("press ENTER to continue... ");
        sc.nextLine();
    }

    public int validateChoice(Scanner sc, Screen scrn) throws InterruptedException {
		while (true) {
			try {
				scrn.clearScreen();

				menuUI.showMenuUI();

				System.out.print("Choose options (1-7): ");
				
				int choice = sc.nextInt();
				sc.nextLine();


				if (choice < 1 || choice > 7) {
					scrn.clearScreen();

					menuUI.showMenuUI();

					System.out.print("Invalid input. Please enter (1-7).");
					Thread.sleep(1300);
					scrn.clearScreen();
				} else {
					return choice;
				}

			} catch (InputMismatchException e) {
				scrn.clearScreen();

				menuUI.showMenuUI();

				System.out.print("Invalid input. Please enter a number.");
				sc.nextLine();
				Thread.sleep(1300);
				scrn.clearScreen();
			}
		}
	}
}
