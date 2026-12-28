package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class IdleState extends  BaseATMState {
    private final AtmMachine atmMachine;

    public IdleState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {
        if (!atmMachine.isValid(card)) throw new IllegalArgumentException("Enter Valid Card");
        atmMachine.setCard(card);

        atmMachine.setState(new CardInsertedState(atmMachine));
    }

    @Override
    public void enterPin(String pin){
        throw new IllegalStateException("Insert Card to Enter Pin!!");
    }

    @Override
    public void withdraw(BigDecimal amount){
        throw new IllegalStateException("Insert Card to withdraw amount");
    }

    @Override
    public void ejectCard(){
        throw new IllegalStateException("Insert Card to eject card");
    }
}
