package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExpenseCommandParser {

    private final Map<String, User> userMap; // userId -> User

    public ExpenseCommandParser(Map<String, User> userMap) {
        this.userMap = userMap;
    }

    public Expense parse(String input) {

        // EXPENSE u1 1000 4 u1 u2 u3 u4 EQUAL
        // EXPENSE u1 1250 2 u2 u3 EXACT 370 880
        // EXPENSE u4 1200 4 u1 u2 u3 u4 PERCENT 40 20 20 20

        String[] tokens = input.split(" ");
        int idx = 1; // skip "EXPENSE"

        User payingUser = userMap.get(tokens[idx++]);

        int amountInPaise = Integer.parseInt(tokens[idx++]) * 100;

        int totalUsers = Integer.parseInt(tokens[idx++]);

        List<User> participants = new ArrayList<>();
        for (int i = 0; i < totalUsers; i++) {
            participants.add(userMap.get(tokens[idx++]));
        }

        ExpenseType expenseType = ExpenseType.valueOf(tokens[idx++]);

        List<Integer> shares = null;

        if (expenseType == ExpenseType.EXACT) {
            shares = new ArrayList<>();
            for (int i = 0; i < totalUsers; i++) {
                shares.add(Integer.parseInt(tokens[idx++])*100);
            }
        }
        else if (expenseType == ExpenseType.PERCENT) {
            shares = new ArrayList<>();
            for (int i = 0; i < totalUsers; i++) {
                shares.add(Integer.parseInt(tokens[idx++]));
            }
        }

        return new Expense(
            amountInPaise,
            payingUser,
            totalUsers,
            participants,
            expenseType,
            shares
        );
    }
}