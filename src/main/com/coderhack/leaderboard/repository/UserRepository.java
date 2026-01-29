package com.coderhack.leaderboard.repository;

import com.coderhack.leaderboard.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}