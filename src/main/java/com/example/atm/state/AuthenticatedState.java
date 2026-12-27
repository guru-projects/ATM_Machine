package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class AuthenticatedState implements ATMState {
    private AtmMachine atmMachine;

    public AuthenticatedState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    public void insertCard(Card card) {
        throw new IllegalStateException("Card Already Inserted!!");
    }
    public void enterPin(String pin){
        throw new IllegalStateException("PIN already authenticated enter withdraw amount");
    }
    public void withdraw(BigDecimal amount){
        if (!atmMachine.isValidAmount(amount)) throw new IllegalStateException("Please Enter valid amount");

        atmMachine.withdraw(amount);
        atmMachine.setState(new AuthenticatedState(atmMachine));
    }
    public void ejectCard(){
        atmMachine.setCard(null);
        atmMachine.setState(new IdleState(atmMachine));
    }
}
