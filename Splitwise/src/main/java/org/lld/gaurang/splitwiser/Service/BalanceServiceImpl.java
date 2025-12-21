package org.lld.gaurang.splitwiser.Service;

import org.lld.gaurang.splitwiser.Entity.*;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class BalanceServiceImpl implements BalanceService {

    public BalanceServiceImpl(BalanceRepository balanceRepository, UserRepository userRepository) {
        this.balanceRepository = balanceRepository;
        this.userRepository = userRepository;
    }

    BalanceRepository balanceRepository ;
    UserRepository userRepository ;

    @Override
    public void saveExpense(Expense expense){
        List<Balance> balanceList = handleExpenseType(expense);
        for(Balance balance : balanceList){
            balanceRepository.saveTxn(balance);
        }
    }

    @Override
    public void show(){
        List<Balance> overallBalanceList = balanceRepository.getAllBalance();
        if (overallBalanceList.isEmpty()) {System.out.println("No Balances");}
        for(Balance balance : overallBalanceList) {
            System.out.println(balance.getLoaningUser().getName() + " owes " + balance.getPayingUser().getName() + ": "+ balance.getAmtInPaisa()/100.0);
        }
    }

    @Override
    public void show(String userId){
        User user = userRepository.getUser(userId);
        List<Balance> overallBalanceList = balanceRepository.getUserBalance(user);
        if (overallBalanceList.isEmpty()) {System.out.println("No Balances");}
        for(Balance balance : overallBalanceList) {
                System.out.println(balance.getLoaningUser().getName() + " owes " + balance.getPayingUser().getName() + ": " + balance.getAmtInPaisa() / 100.0);
        }
    }

   private List<Balance> handleExpenseType(Expense expense){
        List<Balance> balanceList= new ArrayList<>();
        if(expense.getExpenseType().equals(ExpenseType.EQUAL)){
            Integer baseShare = Math.floorDiv(expense.getTxnAmtInPaise(),expense.getTotalParticipatingUsers());
            Integer remainder = expense.getTxnAmtInPaise()%expense.getTotalParticipatingUsers(); 
            //not used remainder but kept it here reason to not use is it is absorbed by the payer
            for(int i=0;i< expense.getTotalParticipatingUsers();i++){
                User userInList = expense.getParticipatingUsers().get(i);
                if(userInList.equals(expense.getPayingUser())){
                    remainder--;
                    continue;
                }
                Integer finalShare = remainder>0?baseShare+1:baseShare;
                remainder--;
                Balance balance = new Balance(expense.getPayingUser(),finalShare,userInList);
                balanceList.add(balance);
            }
        }
        else if (expense.getExpenseType().equals(ExpenseType.EXACT)) {
            for(int i =0 ;i<expense.getTotalParticipatingUsers();i++){
                User userInList = expense.getParticipatingUsers().get(i);
                if(userInList.equals(expense.getPayingUser()))continue;

                Balance balance = new Balance(expense.getPayingUser(),expense.getShareOfUsers().get(i),
                                                  userInList);
                    balanceList.add(balance);
            }
        }
        else if (expense.getExpenseType().equals(ExpenseType.PERCENT)) {

            int n = expense.getTotalParticipatingUsers();
            List<Integer> finalShares = new ArrayList<>(n);

            int totalShareWithoutRemainder = 0;

            // 1. Compute floor shares for ALL participants (including payer)
            for (int i = 0; i < n; i++) {
                int share = Math.floorDiv(
                    expense.getTxnAmtInPaise() * expense.getShareOfUsers().get(i) * 100,
                    10000
                );
                finalShares.add(share);
                totalShareWithoutRemainder += share;
            }

            // 2. Compute remainder
            int remainder = expense.getTxnAmtInPaise() - totalShareWithoutRemainder;

            // 3. Distribute remainder over PARTICIPANTS in order
            int i = 0;
            while (remainder > 0) {
                finalShares.set(i, finalShares.get(i) + 1);
                remainder--;
                i++;
                if (i >= n) i = 0;
            }

            // 4. Create balances (skip payer)
            for (i = 0; i < n; i++) {
                User user = expense.getParticipatingUsers().get(i);
                if (user.equals(expense.getPayingUser())) continue;

                balanceList.add(
                    new Balance(
                        expense.getPayingUser(),
                        finalShares.get(i),
                        user
                    )
                );
            }
        }
       return balanceList;
   }

}
