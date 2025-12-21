package org.lld.gaurang.splitwiser.Service;

import org.lld.gaurang.splitwiser.Command.CommandProcessor;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SplitwiseServiceImpl implements SplitwiseService{

    private final UserRepository userRepository = new UserRepositoryService();

    private final BalanceRepository balanceRepository = new BalanceRepositoryService();

    @Override
    public void startService(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        CommandProcessor commandProcessor = new CommandProcessor(balanceRepository,userRepository);
        while (true) {
            String command = br.readLine().trim().toUpperCase();
            if (command.equals("Q")) System.exit(0);
            commandProcessor.process(command);
        }
    }
}
