package org.lld.gaurang.splitwiser.Repository;

import org.lld.gaurang.splitwiser.Entity.Balance;
import org.lld.gaurang.splitwiser.Entity.User;

import java.util.List;

public interface BalanceRepository {

    void saveTxn(Balance balance);

    List<Balance> getUserBalance(User user);

    List<Balance> getAllBalance();

}
