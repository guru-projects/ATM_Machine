package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class CardInsertedState extends BaseATMState{
    private final AtmMachine atmMachine;

    public CardInsertedState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {
        throw new IllegalStateException("Card Already Inserted!!");
    }

    @Override
    public void enterPin(String pin){
        if (!atmMachine.validatePin(pin)) throw new IllegalArgumentException("Invalid Pin Try again!");

        atmMachine.setState(new AuthenticatedState(atmMachine));
    }

    @Override
    public void withdraw(BigDecimal amount){
        throw new IllegalStateException("Enter Pin to withdraw amount");
    }

    @Override
    public void ejectCard(){
        atmMachine.setCard(null);
        atmMachine.setState(new IdleState(atmMachine));
    }
}
