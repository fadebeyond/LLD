package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Entity.Expense;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;
import org.lld.gaurang.splitwiser.Service.BalanceService;
import org.lld.gaurang.splitwiser.Service.BalanceServiceImpl;

public class ExpenseCommand implements Command{

    private final String input;
    private BalanceRepository balanceRepository;
    private  UserRepository userRepository;

    private final BalanceService balanceService;

    public ExpenseCommand(String input,BalanceRepository balanceRepository,UserRepository userRepository) {
        this.input = input;
        this.balanceRepository=balanceRepository;
        this.userRepository=userRepository;
        this.balanceService= new BalanceServiceImpl(balanceRepository, userRepository);
    }

//    EXPENSE u1 1000 4 u1 u2 u3 u4 EQUAL
//    EXPENSE u1 1250 2 u2 u3 EXACT 370 880
//    EXPENSE u4 1200 4 u1 u2 u3 u4 PERCENT 40 20 20 20
    @Override
    public void execute(){
        ExpenseCommandParser expenseCommandParser = new ExpenseCommandParser(userRepository.getUserMap());
        Expense expense = expenseCommandParser.parse(input);
        balanceService.saveExpense(expense);
    }

}
