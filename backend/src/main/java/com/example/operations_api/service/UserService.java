package com.example.operations_api.service;

import java.util.ArrayList;
import java.util.List;

import com.example.operations_api.model.User;

public class UserService {

    private final List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(1, "Asha Rao", "asha@example.com", "Employee"));
        users.add(new User(2, "Ravi Shah", "ravi@example.com", "Manager"));
    }

    public List<User> listUsers() {
        return new ArrayList<>(users);
    }

    public User findUserById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));
    }
}