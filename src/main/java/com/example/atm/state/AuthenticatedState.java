package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class AuthenticatedState extends BaseATMState {
    private final AtmMachine atmMachine;

    public AuthenticatedState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {
        throw new IllegalStateException("Card Already Inserted!!");
    }

    @Override
    public void enterPin(String pin){
        throw new IllegalStateException("PIN already authenticated enter withdraw amount");
    }

    @Override
    public void withdraw(BigDecimal amount){
        if (!atmMachine.isValidAmount(amount)) throw new IllegalStateException("Please Enter valid amount");

        if (!atmMachine.withdraw(amount)) throw new IllegalStateException("Insufficient Balance");
        atmMachine.setState(new DispenseCashState(atmMachine));
    }

    @Override
    public void ejectCard(){
        atmMachine.setCard(null);
        atmMachine.setState(new IdleState(atmMachine));
    }
}
