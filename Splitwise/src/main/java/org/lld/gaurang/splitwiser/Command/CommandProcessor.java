package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Factory.CommandFactory;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;

public class CommandProcessor {

    public CommandProcessor(BalanceRepository balanceRepository, UserRepository userRepository) {
        this.balanceRepository = balanceRepository;
        this.userRepository = userRepository;
    }

    private final BalanceRepository balanceRepository;
    private final UserRepository userRepository;

    public void process(String input) {
        Command command = CommandFactory.createCommand(input,balanceRepository,userRepository);
        command.execute();
    }
}