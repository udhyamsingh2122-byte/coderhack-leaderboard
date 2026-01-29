package com.coderhack.leaderboard.service;

import com.coderhack.leaderboard.model.User;

import java.util.List;

public interface UserService {

    User registerUser(User user);

    User getUserById(String userId);

    List<User> getAllUsers();

    User updateScore(String userId, int score);

    void deleteUser(String userId);
}