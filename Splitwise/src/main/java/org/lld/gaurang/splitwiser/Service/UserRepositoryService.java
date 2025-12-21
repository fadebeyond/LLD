package org.lld.gaurang.splitwiser.Service;

import org.lld.gaurang.splitwiser.Entity.User;
import org.lld.gaurang.splitwiser.Repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

public class UserRepositoryService implements UserRepository {

    private final HashMap<String,User> userHashMap = new HashMap<>();

    @Override
    public void saveUser(User user) {
        userHashMap.put(user.getUserId(), user);
    }

    @Override
    public User getUser(String userId) {
        return userHashMap.get(userId);
    }

    @Override
    public Map<String,User> getUserMap(){
        return this.userHashMap;
    }
}
