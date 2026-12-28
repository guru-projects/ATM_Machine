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
    public BigDecimal calculate(BigDecimal requestedAmount) {

        int availableNoteCount = getAvailableNoteCount(NOTE.intValue());

        int requiredNoteCount = requestedAmount
                .divideToIntegralValue(NOTE)
                .intValue();

        int notesToDispense = Math.min(requiredNoteCount, availableNoteCount);

        BigDecimal dispenseAmount = NOTE.multiply(BigDecimal.valueOf(notesToDispense));
        BigDecimal remainingAmount = requestedAmount.subtract(dispenseAmount);

        addNotes(NOTE.intValue(), notesToDispense);
        // move to next dispenser

        CashDispenser next = getNextDispenser();

        if (next != null) {
            return next.calculate(remainingAmount);
        }

        return remainingAmount;
    }
}
