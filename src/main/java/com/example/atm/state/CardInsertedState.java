package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class CardInsertedState implements ATMState{
    private AtmMachine atmMachine;

    public CardInsertedState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    public void insertCard(Card card) {
        throw new IllegalStateException("Card Already Inserted!!");
    }
    public void enterPin(String pin){
        if (!atmMachine.validatePin(pin)) throw new IllegalArgumentException("Invalid Pin Try again!");

        atmMachine.setState(new AuthenticatedState(atmMachine));
    }
    public void withdraw(BigDecimal amount){
        throw new IllegalStateException("Insert Card to withdraw anount");
    }
    public void ejectCard(){
        atmMachine.setCard(null);
        atmMachine.setState(new IdleState(atmMachine));
    }
}
