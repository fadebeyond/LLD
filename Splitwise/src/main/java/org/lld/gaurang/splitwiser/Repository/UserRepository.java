package org.lld.gaurang.splitwiser.Repository;

import org.lld.gaurang.splitwiser.Entity.User;

import java.util.Map;

public interface UserRepository {
    void saveUser(User user);

    User getUser(String userId);

    Map<String, User> getUserMap();
}
