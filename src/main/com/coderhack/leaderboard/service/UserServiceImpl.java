package com.coderhack.leaderboard.service;

import com.coderhack.leaderboard.exception.UserNotFoundException;
import com.coderhack.leaderboard.model.User;
import com.coderhack.leaderboard.repository.UserRepository;
import com.coderhack.leaderboard.util.BadgeCalculator;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User registerUser(User user) {
        user.setScore(0);
        user.setBadges(Collections.emptySet());
        return repository.save(user);
    }

    @Override
    public User getUserById(String userId) {
        return repository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "score"));
    }

    @Override
    public User updateScore(String userId, int score) {
        User user = getUserById(userId);
        user.setScore(score);
        user.setBadges(BadgeCalculator.calculateBadges(score));
        return repository.save(user);
    }

    @Override
    public void deleteUser(String userId) {
        User user = getUserById(userId);
        repository.delete(user);
    }
}