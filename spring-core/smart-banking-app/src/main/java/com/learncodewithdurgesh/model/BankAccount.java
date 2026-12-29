package com.learncodewithdurgesh.model;

import java.math.BigDecimal;

public class BankAccount {
    private final String accountNumber;
    private final String holderName;
    private final String holderEmail;
    private BigDecimal balance;

    //constructor to open account:
    public BankAccount(String accountNumber, String holderEmail, String holderName, BigDecimal balance) {
        if (balance.signum() < 0) {
            throw new IllegalArgumentException("Initial Balance cannot be negative !");
        }

        this.accountNumber = accountNumber;
        this.holderEmail = holderEmail;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getHolderEmail() {
        return holderEmail;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    //    deposit money to account
    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    //withdraw money to account
    public void withdraw(BigDecimal amount) {
        validateAmount(amount);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance = balance.subtract(amount);

    }

    private void validateAmount(BigDecimal amount) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

    }

    @Override
    public String toString() {
        return accountNumber + " | " + holderName + " | " + balance;
    }
}
