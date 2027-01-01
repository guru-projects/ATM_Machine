package com.example.atm;

import com.example.atm.dispenser.CashDispenser;
import com.example.atm.dispenser.FiveHundredDispenser;
import com.example.atm.dispenser.HundredDispenser;
import com.example.atm.dispenser.TwoThousandDispenser;
import com.example.atm.machine.AtmMachine;
import com.example.atm.model.ATM;
import com.example.atm.model.Card;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class AtmApplication {

    public static void main(String[] args) {
        SpringApplication.run(AtmApplication.class, args);

        ATM atm = new ATM("atm1",5, 5, 10);
        AtmMachine AtmMachine = new AtmMachine(atm);

        // 1. Create a fresh withdrawal plan
        Map<Integer, Integer> notes = new HashMap<>();

        // 2. Create the dispenser chain (reverse order)
        CashDispenser hundred =
                new HundredDispenser(null, notes, atm);

        CashDispenser fiveHundred =
                new FiveHundredDispenser(hundred, notes, atm);

        CashDispenser twoThousand =
                new TwoThousandDispenser(fiveHundred, notes, atm);

        // 3. Test withdrawal
        BigDecimal amount = BigDecimal.valueOf(5610);

        BigDecimal remaining = twoThousand.calculate(amount);

        System.out.println("Remaining: " + remaining);
        System.out.println("Notes: " + notes);
    }
}
