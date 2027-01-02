package com.codearmy.service;

import com.codearmy.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<Integer, User> usersdb;

    public UserService() {
        usersdb = new HashMap<>();
    }

    public User createUser(User user) {
        usersdb.put(user.getId(), user);
        return user;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(usersdb.values());
    }

    public User getUserById(int id) {
        return usersdb.getOrDefault(id, null);
    }
}


