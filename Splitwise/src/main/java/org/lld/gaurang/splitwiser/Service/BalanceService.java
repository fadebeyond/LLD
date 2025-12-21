package org.lld.gaurang.splitwiser.Service;

import org.lld.gaurang.splitwiser.Entity.Expense;
import org.lld.gaurang.splitwiser.Entity.User;

public interface BalanceService {

    void saveExpense(Expense expense);

    void show();

    void show(String userId);
}
