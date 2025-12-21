package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;
import org.lld.gaurang.splitwiser.Service.BalanceService;
import org.lld.gaurang.splitwiser.Service.BalanceServiceImpl;

public class ShowUserCommand implements Command{

    private final String userId;
    private BalanceRepository balanceRepository;
    private UserRepository userRepository;

    private final BalanceService balanceService;

    public ShowUserCommand(String userId,BalanceRepository balanceRepository, UserRepository userRepository) {
        this.userId = userId;
        this.balanceService = new BalanceServiceImpl(balanceRepository,userRepository);

    }
    @Override
    public void execute(){
        balanceService.show(userId);
    }
}
