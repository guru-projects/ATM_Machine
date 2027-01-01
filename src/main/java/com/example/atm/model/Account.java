package com.example.atm.model;

import java.math.BigDecimal;

public class Account {
    private String accountNumber;
    private BigDecimal balance;

    public Account(String accountNumber, BigDecimal balance) {
        if (accountNumber == null || !accountNumber.matches("\\d{12}")) {
            throw new IllegalArgumentException("Invalid card number");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid Balance");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean debit(BigDecimal debitAmount) {
        if (debitAmount == null ||
                debitAmount.compareTo(BigDecimal.ZERO) <= 0 ||
                debitAmount.compareTo(balance) > 0)
            return false;

        balance = balance.subtract(debitAmount);

        return true;
    }
}
