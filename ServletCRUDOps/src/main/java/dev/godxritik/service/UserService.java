package dev.godxritik.service;

import dev.godxritik.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userDB;

    public UserService(){
        userDB = new HashMap<>();
    }

    public User createUser(User user) {
        userDB.put(user.getId(), user);
        return user;
    }

    public List<User> getAllUsers() {
        return (List<User>) userDB.values();
    }

    public User getUserById(Integer id) {
        return userDB.getOrDefault(id, null);
    }
}
