package org.lld.gaurang.splitwiser.Command;

import org.lld.gaurang.splitwiser.Entity.User;
import org.lld.gaurang.splitwiser.Repository.UserRepository;
import org.lld.gaurang.splitwiser.Service.UserRepositoryService;

public class CreateUserCommand implements  Command{

    public CreateUserCommand(String userInfo , UserRepository userRepository) {
        this.userInfo = userInfo;
        this.userRepository= userRepository;
    }

    private final String userInfo;
    private final UserRepository userRepository;
    @Override
    public void execute(){
        String[] fields = userInfo.split(" ");
        User user = new User(fields[1],fields[2],Integer.parseInt(fields[3]),fields[4]);
        userRepository.saveUser(user);
    }
}
