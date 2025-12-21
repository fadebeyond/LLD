package org.lld.gaurang.splitwiser.Entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Expense {


    public Integer getTxnAmtInPaise() {
        return txnAmtInPaise;
    }

    public void setTxnAmtInPaise(Integer txnAmtInPaise) {
        this.txnAmtInPaise = txnAmtInPaise;
    }

    public User getPayingUser() {
        return payingUser;
    }

    public void setPayingUser(User payingUser) {
        this.payingUser = payingUser;
    }

    public Integer getTotalParticipatingUsers() {
        return totalParticipatingUsers;
    }

    public void setTotalParticipatingUsers(Integer totalParticipatingUsers) {
        this.totalParticipatingUsers = totalParticipatingUsers;
    }

    public List<User> getParticipatingUsers() {
        return participatingUsers;
    }

    public void setParticipatingUsers(List<User> participatingUsers) {
        this.participatingUsers = participatingUsers;
    }

    public ExpenseType getExpenseType() {
        return expenseType;
    }

    public void setExpenseType(ExpenseType expenseType) {
        this.expenseType = expenseType;
    }

    public List<Integer> getShareOfUsers() {
        return shareOfUsers;
    }

    public void setShareOfUsers(List<Integer> shareOfUsers) {
        this.shareOfUsers = shareOfUsers;
    }

//    public Expense(Expense expense, Integer txnAmtInPaise) {
//        this.txnAmtInPaise = txnAmtInPaise;
//        this.payingUser = expense.payingUser; // User identity is safe to share
//        this.totalParticipatingUsers = expense.totalParticipatingUsers;
//        this.expenseType = expense.expenseType;
//
//        // Defensive copies of mutable collections
//        this.participatingUsers = expense.participatingUsers == null
//                                  ? null
//                                  : new ArrayList<>(expense.participatingUsers);
//
//        this.shareOfUsers = expense.shareOfUsers == null
//                            ? null
//                            : new ArrayList<>(expense.shareOfUsers);
//    }

    public Expense(Integer txnAmtInPaise, User payingUser, Integer totalParticipatingUsers, List<User> participatingUsers,
                   ExpenseType expenseType, List<Integer> shareOfUsers) {
        this.txnAmtInPaise = txnAmtInPaise;
        this.payingUser = payingUser;
        this.totalParticipatingUsers = totalParticipatingUsers;
        this.participatingUsers = participatingUsers;
        this.expenseType = expenseType;
        this.shareOfUsers = shareOfUsers;
    }
    public Expense(Integer txnAmtInPaise, User payingUser, Integer totalParticipatingUsers, List<User> participatingUsers) {
        this.txnAmtInPaise = txnAmtInPaise;
        this.payingUser = payingUser;
        this.totalParticipatingUsers = totalParticipatingUsers;
        this.participatingUsers = participatingUsers;
        this.expenseType = ExpenseType.EQUAL;
    }

    private Integer txnAmtInPaise;

    private User payingUser;

    private Integer totalParticipatingUsers;

    private List<User> participatingUsers;

    private ExpenseType expenseType;

    private List<Integer> shareOfUsers;


}
