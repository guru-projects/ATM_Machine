package com.example.atm.state;

import com.example.atm.model.Card;

import java.math.BigDecimal;

public interface ATMState {
    void insertCard(Card card);
    void enterPin(String pin);
    void withdraw(BigDecimal amount);
    void ejectCard();
}
