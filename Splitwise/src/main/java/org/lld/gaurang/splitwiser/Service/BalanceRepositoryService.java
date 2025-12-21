package org.lld.gaurang.splitwiser.Service;

import org.lld.gaurang.splitwiser.Entity.Balance;
import org.lld.gaurang.splitwiser.Entity.Pair;
import org.lld.gaurang.splitwiser.Entity.User;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BalanceRepositoryService implements BalanceRepository {

    public BalanceRepositoryService() {
        balanceMap= new HashMap<>();
    }

    private final HashMap<Pair<User,User>,Balance> balanceMap ;

    @Override
    public void saveTxn(Balance balance) {
        Pair<User,User> userPair =  new Pair<>(balance.getPayingUser(),balance.getLoaningUser());
        updateUserBalance(userPair,balance);
    }

    private void updateUserBalance(Pair<User,User> userPair,Balance balance){
        Pair<User,User> oppositeUserPair = new Pair<>(userPair.getSecond(),userPair.getFirst());
        if(balanceMap.containsKey(userPair)){
            Balance oldUserPairBalance = balanceMap.get(userPair);
            Integer newUpdatedBalance = balance.getAmtInPaisa()+ oldUserPairBalance.getAmtInPaisa();
            Balance updatedUserPairBalance = new Balance(userPair.getFirst(),newUpdatedBalance,userPair.getSecond());
            balanceMap.put(userPair,updatedUserPairBalance);
        }
        //check if opposite mapping is present
        else if (balanceMap.containsKey(oppositeUserPair)) {
            Balance oppositeUserPairBalance = balanceMap.get(oppositeUserPair);
            if(balance.getAmtInPaisa()>oppositeUserPairBalance.getAmtInPaisa()){
                Integer diffAmt = balance.getAmtInPaisa()-oppositeUserPairBalance.getAmtInPaisa();
                balanceMap.remove(oppositeUserPair);
                balanceMap.put(userPair,new Balance(userPair.getFirst(),diffAmt,userPair.getSecond()));
            }
            else if(balance.getAmtInPaisa().equals(oppositeUserPairBalance.getAmtInPaisa())) {
                balanceMap.remove(oppositeUserPair);
            }
            else{
               Integer newUpdatedAmt = oppositeUserPairBalance.getAmtInPaisa()-balance.getAmtInPaisa();
               Balance updatedBalance  = new Balance(oppositeUserPair.getFirst(),newUpdatedAmt,oppositeUserPair.getSecond());
               balanceMap.put(oppositeUserPair,updatedBalance);
            }
        }
        else{
        balanceMap.put(userPair,balance);
        }
    }

    @Override
    public List<Balance> getUserBalance(User user) {
    List<Balance> userBalanceList =  new ArrayList<>();
    for(Map.Entry<Pair<User,User>, Balance> entry : balanceMap.entrySet()){
        if(entry.getKey().getFirst().equals(user) || entry.getKey().getSecond().equals(user)){
            userBalanceList.add(entry.getValue());
        }
    }
    return userBalanceList;
    }

    @Override
    public List<Balance> getAllBalance() {
        List<Balance> allBalanceList =  new ArrayList<>();
        for(Map.Entry<Pair<User,User>, Balance> entry : balanceMap.entrySet()){
            allBalanceList.add(entry.getValue());
        }
        return allBalanceList;
    }
}
