package com.example.atm.model;

import java.time.YearMonth;

public class Card {
    private String cardNumber;
    private YearMonth expiryDate;
    private String pin;
    private Account account;

    public Card(String cardNumber, YearMonth expiryDate, String pin, Account account) {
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
