package com.example.atm.machine;

import com.example.atm.model.ATM;
import com.example.atm.model.Card;
import com.example.atm.state.ATMState;
import com.example.atm.state.IdleState;

import java.math.BigDecimal;
import java.time.YearMonth;

public class AtmMachine {
    private final ATM atm;
    private ATMState currentState;
    private Card currentCard;

    public AtmMachine (ATM atm) {
        this.atm = atm;
        this.currentState = new IdleState(this);
    }

    public boolean isValid(Card card) {
        if (card == null) {
            return false;
        }

        return !card.getExpiryDate().isBefore(YearMonth.now());
    }

    public void setState(ATMState state) {
        currentState = state;
    }

    public void setCard(Card card) {
        currentCard = card;
    }

    public boolean validatePin(String pin) {

        return currentState != null
                && pin != null
                && pin.equals(currentCard.getPin());
    }

    public boolean isValidAmount(BigDecimal amount) {
        if (currentCard == null || amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (amount.remainder(BigDecimal.valueOf(100))
                .compareTo(BigDecimal.ZERO) != 0) {
            return false;
        }

        BigDecimal availableAmount = currentCard.getAccount().getBalance();

        return amount.compareTo(availableAmount) <= 0;
    }

    public boolean withdraw(BigDecimal amount) {
        return currentCard.getAccount().debit(amount);
    }
}
