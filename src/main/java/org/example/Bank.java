
package org.example;

import java.math.BigDecimal;
import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts;

    public Bank() {

        accounts = new HashMap<>();

        // Creating sample accounts

        Account account1 = new Account(
                "user123",
                "1234",
                "1001",
                new BigDecimal("10000.00")
        );

        Account account2 = new Account(
                "user456",
                "5678",
                "1002",
                new BigDecimal("5000.00")
        );

        accounts.put(account1.getUserId(), account1);
        accounts.put(account2.getUserId(), account2);
    }

    // User authentication

    public Account authenticate(String userId, String pin) {

        Account account = accounts.get(userId);

        if (account != null && account.checkPin(pin)) {
            return account;
        }

        return null;
    }

    // Find account using account ID

    public Account findAccount(String accountId) {

        for (Account account : accounts.values()) {

            if (account.getAccountId().equals(accountId)) {
                return account;
            }
        }

        return null;
    }

    // Transfer money

    public boolean transfer(Account sender,
                            String recipientId,
                            BigDecimal amount) {

        Account receiver = findAccount(recipientId);

        if (receiver == null) {
            System.out.println("Recipient account not found.");
            return false;
        }

        if (sender.getAccountId().equals(recipientId)) {
            System.out.println("Cannot transfer to your own account.");
            return false;
        }

        if (sender.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient Funds!");
            return false;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.addTransaction(
                new Transaction(
                        "TRANSFER",
                        amount,
                        "Money transferred to Account " + recipientId
                )
        );

        receiver.addTransaction(
                new Transaction(
                        "RECEIVED",
                        amount,
                        "Money received from Account " +
                                sender.getAccountId()
                )
        );

        System.out.println("Transfer successful!");
        System.out.println("Transferred Amount: Rs. " + amount);

        return true;
    }
}
