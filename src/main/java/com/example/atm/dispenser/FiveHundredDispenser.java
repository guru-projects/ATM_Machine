package com.example.atm.dispenser;

import com.example.atm.model.ATM;

import java.math.BigDecimal;
import java.util.Map;

public class FiveHundredDispenser extends  CashDispenser {
    private final BigDecimal NOTE = BigDecimal.valueOf(500);

    public FiveHundredDispenser(CashDispenser cashDispenser, Map<Integer, Integer> notes, ATM atm) {
        super(cashDispenser, notes, atm);
    }

    @Override
    public BigDecimal getNote() {
        return NOTE;
    }
}
