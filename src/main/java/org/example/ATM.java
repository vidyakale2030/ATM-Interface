
package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    // Start ATM application

    public void start() {

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        Account account = login();

        if (account != null) {
            showMenu(account);
        }
    }

    // Login system

    private Account login() {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            Account account = bank.authenticate(userId, pin);

            if (account != null) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, " + account.getUserId());

                return account;
            }

            attempts++;

            System.out.println("Invalid User ID or PIN!");

            if (attempts < 3) {
                System.out.println(
                        "Remaining attempts: " + (3 - attempts)
                );
            }
        }

        System.out.println("\nToo many incorrect attempts.");
        System.out.println("Access Denied!");

        return null;
    }

    // Main menu

    private void showMenu(Account account) {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("           ATM MENU");
            System.out.println("================================");

            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            System.out.println("================================");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    transactionHistory(account);
                    break;

                case "2":
                    withdraw(account);
                    break;

                case "3":
                    deposit(account);
                    break;

                case "4":
                    transfer(account);
                    break;

                case "5":
                    System.out.println("\nThank you for using our ATM!");
                    System.out.println("Have a nice day!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Transaction history

    private void transactionHistory(Account account) {

        ArrayList<Transaction> transactions =
                account.getTransactions();

        System.out.println("\n================================");
        System.out.println("       TRANSACTION HISTORY");
        System.out.println("================================");

        if (transactions.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            for (Transaction transaction : transactions) {
                transaction.displayTransaction();
            }
        }

        System.out.println("--------------------------------");
        System.out.println("Current Balance: Rs. " +
                account.getBalance());
    }

    // Withdraw money

    private void withdraw(Account account) {

        System.out.print("Enter withdrawal amount: Rs. ");

        BigDecimal amount = readAmount();

        if (amount == null) {
            return;
        }

        if (account.withdraw(amount)) {

            account.addTransaction(
                    new Transaction(
                            "WITHDRAWAL",
                            amount,
                            "Cash withdrawn"
                    )
            );

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: Rs. " +
                    account.getBalance());

        } else {

            System.out.println("Insufficient Funds!");
        }
    }

    // Deposit money

    private void deposit(Account account) {

        System.out.print("Enter deposit amount: Rs. ");

        BigDecimal amount = readAmount();

        if (amount == null) {
            return;
        }

        account.deposit(amount);

        account.addTransaction(
                new Transaction(
                        "DEPOSIT",
                        amount,
                        "Cash deposited"
                )
        );

        System.out.println("Deposit successful!");
        System.out.println("Updated Balance: Rs. " +
                account.getBalance());
    }

    // Transfer money

    private void transfer(Account account) {

        System.out.print("Enter recipient Account ID: ");

        String recipientId = scanner.nextLine();

        System.out.print("Enter transfer amount: Rs. ");

        BigDecimal amount = readAmount();

        if (amount == null) {
            return;
        }

        bank.transfer(account, recipientId, amount);
    }

    // Validate amount

    private BigDecimal readAmount() {

        try {

            BigDecimal amount =
                    new BigDecimal(scanner.nextLine());

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {

                System.out.println(
                        "Please enter an amount greater than zero."
                );

                return null;
            }

            return amount;

        } catch (NumberFormatException e) {

            System.out.println("Invalid amount! Enter a valid number.");

            return null;
        }
    }
}
