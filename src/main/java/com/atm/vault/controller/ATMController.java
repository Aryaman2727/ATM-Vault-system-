package com.atm.vault.controller;

import com.atm.vault.database.DBConnection;
import com.atm.vault.service.ATMService;

import java.util.Scanner;

/**
 * A simple console-based controller for the ATM Vault System.
 */
public class ATMController {
    private final ATMService service;

    public ATMController(ATMService service) {
        this.service = service;
    }

    public void start() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to ATM Vault System\n");

            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            if (!service.authenticate(accountNumber, pin)) {
                System.out.println("Authentication failed. Please try again.");
                return;
            }

            boolean running = true;
            while (running) {
                System.out.println("\nSelect an option:");
                System.out.println("1) Check balance");
                System.out.println("2) Deposit");
                System.out.println("3) Withdraw");
                System.out.println("4) Exit");
                System.out.print("Choice: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" -> {
                        service.checkBalance(accountNumber)
                                .ifPresentOrElse(
                                        balance -> System.out.printf("Current balance: $%.2f\n", balance),
                                        () -> System.out.println("Account not found."));
                    }
                    case "2" -> {
                        System.out.print("Amount to deposit: ");
                        double amount = parseDouble(scanner.nextLine());
                        if (amount <= 0) {
                            System.out.println("Deposit amount must be greater than 0.");
                        } else if (service.deposit(accountNumber, amount)) {
                            System.out.println("Deposit successful.");
                        } else {
                            System.out.println("Deposit failed.");
                        }
                    }
                    case "3" -> {
                        System.out.print("Amount to withdraw: ");
                        double amount = parseDouble(scanner.nextLine());
                        if (amount <= 0) {
                            System.out.println("Withdrawal amount must be greater than 0.");
                        } else if (service.withdraw(accountNumber, amount)) {
                            System.out.println("Withdrawal successful.");
                        } else {
                            System.out.println("Withdrawal failed: insufficient funds or invalid amount.");
                        }
                    }
                    case "4" -> {
                        running = false;
                        System.out.println("Thank you for using ATM Vault System.");
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }

    private double parseDouble(String input) {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        ATMService service = new ATMService(db);
        ATMController controller = new ATMController(service);
        controller.start();
    }
}
