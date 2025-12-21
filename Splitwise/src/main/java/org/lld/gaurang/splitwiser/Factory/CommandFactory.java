package org.lld.gaurang.splitwiser.Factory;

import org.lld.gaurang.splitwiser.Command.*;
import org.lld.gaurang.splitwiser.Repository.BalanceRepository;
import org.lld.gaurang.splitwiser.Repository.UserRepository;

public class CommandFactory {


    public static Command createCommand(String input, BalanceRepository balanceRepository, UserRepository userRepository) {

        String[] tokens = input.split(" ");

        if (tokens[0].equals(CommandsEnum.SHOW.getCommandName())) {
            if (tokens.length == 1) {
                return new ShowAllCommand(balanceRepository,userRepository);
            } else if (tokens.length == 2) {
                return new ShowUserCommand(tokens[1],balanceRepository,userRepository);
            }
        }
        else if (tokens[0].equals(CommandsEnum.EXPENSE.getCommandName())) {
            return new ExpenseCommand(input,balanceRepository,userRepository);
        }
        else if (tokens[0].equals(CommandsEnum.CREATEUSERS.getCommandName())) {
            return  new CreateUserCommand(input,userRepository);
        }
        throw new IllegalArgumentException("Invalid command");

    }
}