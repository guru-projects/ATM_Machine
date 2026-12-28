package com.example.atm.dispenser;

import com.example.atm.model.ATM;

import java.math.BigDecimal;
import java.util.Map;

public abstract class CashDispenser {
    private final ATM atm;
    private CashDispenser nextDispenser;
    private final Map<Integer,Integer> notes;

    public CashDispenser(CashDispenser cashDispenser, Map<Integer, Integer> notes, ATM atm) {
        this.nextDispenser = cashDispenser;
        this.notes = notes;
        this.atm = atm;
    }

    public void setNext(CashDispenser next) {
        this.nextDispenser = next;
    }

    public abstract BigDecimal calculate(BigDecimal amount);

    protected void addNotes(int denomination, int count) {
        notes.put(denomination, count);
    }

    protected int getAvailableNoteCount(int denomination) {
        if (denomination == 2000)
            return atm.getTwoThousandCount();
        else if (denomination == 500) {
            return atm.getFiveHundredCount();
        } else if (denomination == 100)
            return atm.getHundredCount();

        throw new IllegalArgumentException("Unsupported denomination");
    }

    protected CashDispenser getNextDispenser() {
        return nextDispenser;
    }
}
