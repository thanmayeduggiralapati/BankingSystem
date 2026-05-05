package com.bankapp.app;
import java.util.List;
import java.util.Scanner;

import com.bankapp.model.Transaction;
import com.bankapp.service.BankService;
public class ConsoleApp {

	public static void main(String[] args) {
		BankService bank = new BankService();
		Scanner sc = new Scanner(System.in);
		
		while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt(sc);

            if (choice == 1) {
                createAccount(sc, bank);
            } else if (choice == 2) {
                loginMenu(sc, bank);
            } else if (choice == 3) {
                System.out.println("Thank you! Exiting...");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
	private static void createAccount(Scanner sc, BankService bank) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial deposit: ");
        double deposit = readDouble(sc);

        System.out.print("Set 4-digit PIN: ");
        int pin = readInt(sc);

        try {
            long accNo = bank.createSavingsAccount(name, deposit, pin);
            System.out.println(" Account created successfully!");
            System.out.println("Your Account Number is: " + accNo);
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    private static void loginMenu(Scanner sc, BankService bank) {
        System.out.print("Enter account number: ");
        long accNo = readLong(sc);

        System.out.print("Enter PIN: ");
        int pin = readInt(sc);
        if (!bank.authenticate(accNo, pin)) {
            System.out.println(" Login failed. Wrong account number or PIN.");
            return;
        }

        System.out.println("Login successful!");

        while (true) {
            System.out.println("\n--- Account Menu (" + accNo + ") ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Mini Statement");
            System.out.println("5. Check Balance");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int ch = readInt(sc);

            if (ch == 1) {
                System.out.print("Enter deposit amount: ");
                double amt = readDouble(sc);
                try {
                    bank.deposit(accNo, amt);
                    System.out.println("Deposited successfully.");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            } else if (ch == 2) {
                System.out.print("Enter withdraw amount: ");
                double amt = readDouble(sc);
                try {
                    boolean ok = bank.withdraw(accNo, amt);
                    System.out.println(ok ? "Withdraw successful." : "❌ Withdraw failed (check balance/min balance).");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            } else if (ch == 3) {
                System.out.print("Enter receiver account number: ");
                long toAcc = readLong(sc);
                System.out.print("Enter amount: ");
                double amt = readDouble(sc);

                try {
                    boolean ok = bank.transfer(accNo, toAcc, amt);
                    System.out.println(ok ? " Transfer successful." : "❌ Transfer failed (check balance/min balance).");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            } else if (ch == 4) {
                System.out.println("\n--- Mini Statement ---");
                List<Transaction> list = bank.getTransactions(accNo);
                if (list.isEmpty()) {
                    System.out.println("No transactions yet.");
                } else {
                    // print last 5 transactions
                    int start = Math.max(0, list.size() - 5);
                    for (int i = start; i < list.size(); i++) {
                        System.out.println(list.get(i));
                    }
                }

            } else if (ch == 5) {
                System.out.println("Current Balance: " + bank.getBalance(accNo));

            } else if (ch == 6) {
                System.out.println("Logged out successfully.");
                break;

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ---------------- SAFE INPUT HELPERS ----------------

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static long readLong(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Long.parseLong(s);
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (Exception e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}


