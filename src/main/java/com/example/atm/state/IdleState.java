package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class IdleState implements  ATMState {
    private AtmMachine atmMachine;

    public IdleState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    public void insertCard(Card card) {
        if (!atmMachine.isValid(card)) throw new IllegalArgumentException("Enter Valid Card");
        atmMachine.setCard(card);

        atmMachine.setState(new CardInsertedState(atmMachine));
    }
    public void enterPin(String pin){
        throw new IllegalStateException("Insert Card to Enter Pin!!");
    }
    public void withdraw(BigDecimal amount){
        throw new IllegalStateException("Insert Card to withdraw anount");
    }
    public void ejectCard(){
        throw new IllegalStateException("Insert Card to eject card");
    }
}
