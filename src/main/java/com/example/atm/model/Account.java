package com.example.atm.model;

import java.math.BigDecimal;

public class Account {
    private String accountNumber;
    private BigDecimal balance;

    public Account(String accountNumber, BigDecimal balance) {
        if (accountNumber == null || balance == null) {
            throw new IllegalArgumentException("Account details cannot be null");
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

    public String debit(BigDecimal debitAmount) {
        if (debitAmount == null)
            return "Reject - Amount cannot be null";

        if (debitAmount.compareTo(BigDecimal.ZERO) <= 0)
            return "Reject - Invalid Amount";

        if (debitAmount.compareTo(balance) > 0)
            return "Reject - Insufficient Balance";

        balance = balance.subtract(debitAmount);

        return "Balance: " + balance;
    }
}
