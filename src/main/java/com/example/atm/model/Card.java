package com.example.atm.model;

import java.time.YearMonth;

public class Card {
    private String cardNumber;
    private YearMonth expiryDate;
    private String pin;
    private Account account;

    public Card(String cardNumber, YearMonth expiryDate, String pin, Account account) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Invalid card number");
        }

        if (expiryDate == null) {
            throw new IllegalArgumentException("Invalid card");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN format");
        }

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.pin = pin;
        this.account = account;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public YearMonth getExpiryDate() {
        return expiryDate;
    }

    public String getPin() {
        return pin;
    }

    public Account getAccount() {
        return account;
    }
}
