
package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Account {

    private String userId;
    private String pin;
    private String accountId;
    private BigDecimal balance;

    private ArrayList<Transaction> transactions;

    public Account(String userId, String pin,
                   String accountId, BigDecimal balance) {

        this.userId = userId;
        this.pin = pin;
        this.accountId = accountId;
        this.balance = balance;

        transactions = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountId() {
        return accountId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public boolean withdraw(BigDecimal amount) {

        if (balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
            return true;
        }

        return false;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
