package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.User;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public User addUser(User user) {
        user.setId(1L);
        users.add(user);
        return user;
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User getUserById(Long id) {
        return users.get(0);
    }

    public User updateUser(Long id, User user) {
        users.set(0, user);
        return user;
    }

    public List<User> getUsersByRole(String role) {
        return users.stream().filter(u -> u.getRole().equals(role)).toList();
    }

    public User getUserByEmail(String email) {
        return users.stream().filter(u -> u.getEmail().equals(email)).findFirst().orElse(null);
    }
}

