package com.example.atm.dispenser;

import com.example.atm.model.ATM;

import java.math.BigDecimal;
import java.util.Map;

public class TwoThousandDispenser extends CashDispenser{
    private final BigDecimal NOTE = BigDecimal.valueOf(2000);

    public TwoThousandDispenser(CashDispenser cashDispenser, Map<Integer, Integer> notes, ATM atm) {
        super(cashDispenser, notes, atm);
    }

    @Override
    public BigDecimal getNote() {
        return NOTE;
    }
}
