package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;
import org.lld.gaurang.splitwiser.Service.BalanceService;
import org.lld.gaurang.splitwiser.Service.BalanceServiceImpl;

public class ShowAllCommand implements Command {

    private final BalanceService balanceService;

    public ShowAllCommand(BalanceRepository balanceRepository, UserRepository userRepository) {
        this.balanceService = new BalanceServiceImpl(balanceRepository, userRepository);
    }

    @Override
    public void execute() {
        balanceService.show();
    }
}
