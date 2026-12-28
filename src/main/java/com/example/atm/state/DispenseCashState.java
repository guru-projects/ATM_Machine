package com.example.atm.state;

import com.example.atm.machine.AtmMachine;
import com.example.atm.model.Card;

import java.math.BigDecimal;

public class DispenseCashState extends BaseATMState{
    private final AtmMachine atmMachine;

    public DispenseCashState(AtmMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    public void insertCard(Card card) {
        throw new IllegalStateException("Card Already Inserted!!");
    }

    public void enterPin(String pin){
        throw new IllegalStateException("PIN already authenticated enter withdraw amount");
    }

    public void withdraw(BigDecimal amount){
        throw new IllegalStateException("Amount already Withdrawn");
    }

    public void ejectCard(){
        atmMachine.setCard(null);
        atmMachine.setState(new IdleState(atmMachine));
    }
}
