package com.example.atm.machine;

import com.example.atm.model.ATM;
import com.example.atm.model.Card;
import com.example.atm.state.ATMState;
import com.example.atm.state.IdleState;

import java.math.BigDecimal;

public class AtmMachine {
    private ATM atm;
    private ATMState currentState;
    private Card currentCard;

    public AtmMachine (ATM atm) {
        this.atm = atm;
        this.currentState = new IdleState(this);
    }

    public boolean isValid(Card card) {
        return true;
    }

    public void setState(ATMState state) {
        currentState = state;
    }

    public void setCard(Card card) {
        currentCard = card;
    }

    public boolean validatePin(String pin) {
        return true;
    }

    public boolean isValidAmount(BigDecimal amount) {
        return true;
    }

    public void withdraw(BigDecimal amount) {
    }
}
