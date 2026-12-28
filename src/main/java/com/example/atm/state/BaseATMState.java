package com.example.atm.state;

import com.example.atm.model.Card;

import java.math.BigDecimal;

public abstract class BaseATMState implements ATMState {

    public void insertCard(Card card) {
        throw new IllegalStateException("Operation not allowed");
    }

    public void enterPin(String pin) {
        throw new IllegalStateException("Operation not allowed");
    }

    public void withdraw(BigDecimal amount) {
        throw new IllegalStateException("Operation not allowed");
    }

    public void ejectCard() {
        throw new IllegalStateException("Operation not allowed");
    }
}
