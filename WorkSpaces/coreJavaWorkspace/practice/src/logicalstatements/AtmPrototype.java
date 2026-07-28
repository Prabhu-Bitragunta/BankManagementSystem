package logicalstatements;

import java.util.Scanner;

public class AtmPrototype {
	double balance = 450000;
	double dailyWithdrawLimit = 50000;
	int dailyTransactionCount = 4;
	int checkBalanceLimit = 2;
	int pin = 4545;
	static Scanner sc = new Scanner(System.in);

	void withdraw() {
		System.out.println("Enter Amount to withdraw :");
		double amount = sc.nextDouble();
		if (dailyTransactionCount != 0) {
			if (amount <= dailyWithdrawLimit) {
				if (amount <= balance) {
					balance -= amount;
					dailyWithdrawLimit -= amount;
					dailyTransactionCount--;
					System.out.println("Amount withdraw successful!!");
				} else {
					System.out.println("Insufficient Funds in your account");
					System.out.println("Withdraw Unsuccessful!!");
				}
			} else {
				System.out.println("Withdrawl amount exceeds your daily limit,try lower amount!!");
			}
		} else {
			System.out.println(
					"Unable to process your withdrawl request!\n as your daily transaction count is exceeded!!");
		}
	}

	void checkBalance() {

		if (checkBalanceLimit > 0) {
			System.out.println("Your current balance :" + balance);
			checkBalanceLimit--;
		} else {
			System.out.println("your check balance limit is over!!");
		}
	}

	void deposit() {
		System.out.println("Enter amount to deposit :");
		balance += sc.nextDouble();
		System.out.println("Deposited successfully!!");
	}

	boolean checkPin(int enteredpin) {
		return enteredpin == pin;
	}

	public static void main(String[] args) {
		AtmPrototype atm = new AtmPrototype();
		do {
			System.out.println("Welcome to Pradeep Atm Services");
			System.out.println("-------------------------------");
			System.out.println("Enter Your Pin :");
			int enteredPin=sc.nextInt();
			if (atm.checkPin(enteredPin)) {
				System.out.println("Choose any service :");
				System.out.println("1.Withdraw");
				System.out.println("2.Deposit");
				System.out.println("3.Check Balance");
				int choice = sc.nextInt();
				switch (choice) {
				case 1 -> atm.withdraw();
				case 2 -> atm.deposit();
				case 3 -> atm.checkBalance();
				default -> {
					System.out.println("Invalid Options choose among 1-3");
					System.out.println("Thank You!\nvisit again!");
				}
				}
			} else {
				System.out.println("Incorrect Pin");
			}
			System.out.println("Do you want to do more operations (Y/N)??");
		} while (sc.next().equalsIgnoreCase("y"));

	}

}
