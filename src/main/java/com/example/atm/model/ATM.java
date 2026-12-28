package com.example.atm.model;

import java.math.BigDecimal;

public class ATM {
    private String id;
    private int twoThousandCount;
    private int fiveHundredCount;
    private int hundredCount;

    public ATM (String id, int twoThousandCount, int fiveHundredCount, int hundredCount) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ATM id cannot be null or Empty");
        }

        if(twoThousandCount < 0 || hundredCount < 0 || fiveHundredCount < 0) {
            throw new IllegalArgumentException("Notes count cannot be negative value");
        }

        this.id = id;
        this.hundredCount = hundredCount;
        this.fiveHundredCount = fiveHundredCount;
        this.twoThousandCount = twoThousandCount;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getCashAvailable() {
        BigDecimal total = BigDecimal.ZERO;

        total = total.add(BigDecimal.valueOf(hundredCount).multiply(BigDecimal.valueOf(100)));
        total = total.add(BigDecimal.valueOf(twoThousandCount).multiply(BigDecimal.valueOf(2000)));
        total = total.add(BigDecimal.valueOf(fiveHundredCount).multiply(BigDecimal.valueOf(500)));

        return total;
    }

    public int getTwoThousandCount() {
        return twoThousandCount;
    }

    public int getFiveHundredCount() {
        return fiveHundredCount;
    }

    public int getHundredCount() {
        return hundredCount;
    }
}
