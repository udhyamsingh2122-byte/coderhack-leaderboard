package com.coderhack.leaderboard.controller;

import com.coderhack.leaderboard.dto.UserRequestDTO;
import com.coderhack.leaderboard.dto.UserResponseDTO;
import com.coderhack.leaderboard.model.User;
import com.coderhack.leaderboard.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@Valid @RequestBody UserRequestDTO dto) {
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setUsername(dto.getUsername());
        return service.registerUser(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }

    @GetMapping("/{userId}")
    public User getById(@PathVariable String userId) {
        return service.getUserById(userId);
    }

    @PutMapping("/{userId}")
    public User updateScore(@PathVariable String userId,
                            @RequestParam int score) {
        return service.updateScore(userId, score);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String userId) {
        service.deleteUser(userId);
    }
}