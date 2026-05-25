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
    Scanner sc = new Scanner(System.in);
    Screen scrn = new Screen();
    ShowMenu showMenu = new ShowMenu();

    public void startSystem() throws InterruptedException {

		login.promptLogin(sc, scrn);
		mainSystem();
	}

    public void mainSystem() throws InterruptedException {

		ProcessAnimation processAnimation = new ProcessAnimation();
		OpenAccount openAccount = new OpenAccount();

		boolean isRunning = true;

		while (isRunning) {
			int choice = validateChoice();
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
					enterToContinue();
					scrn.clearScreen();
				}
				case 4 -> {
					withdraw.withdrawBalance(sc, scrn);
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
					System.out.print("""
					┌────────────────────────────────────┐
					│     Logging out. See you soon!     │
					└────────────────────────────────────┘
					""");
					Thread.sleep(2000);
					scrn.clearScreen();
					startSystem();
					return;
				}
				case 7 -> {
					scrn.clearScreen();
					System.out.print("""
					┌────────────────────────────────────┐
					│   Thank you for banking with us.   │
					└────────────────────────────────────┘
					""");
					System.out.println();
					processAnimation.exitProcessAnimation(scrn);
					isRunning = false;
				}
                default -> {
					scrn.clearScreen();
					System.out.print("""
					┌────────────────────────────────────────┐
					│	Invalid choice. Please enter 1-7.	 │
					└────────────────────────────────────────┘
					""");
					Thread.sleep(1300);
                    scrn.clearScreen();
                }
            }
		}
	}

    public void enterToContinue() {
        System.out.print("press ENTER to continue... ");
        sc.nextLine();
    }

    public int validateChoice() throws InterruptedException {
		while (true) {
			try {
				showMenu.showMenu();
				int choice = sc.nextInt();
				sc.nextLine();
				return choice;
			} catch (InputMismatchException e) {
				System.out.println("\n[!] Invalid input. Please enter a number.");
				sc.nextLine();
				Thread.sleep(1300);
				scrn.clearScreen();
			}
		}
	}
}
