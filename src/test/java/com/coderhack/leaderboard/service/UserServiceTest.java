package com.coderhack.leaderboard.service;

import com.coderhack.leaderboard.exception.UserNotFoundException;
import com.coderhack.leaderboard.model.User;
import com.coderhack.leaderboard.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository repository;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(UserRepository.class);
        service = new UserServiceImpl(repository);
    }

    @Test
    void registerUser_shouldSetScoreZeroAndEmptyBadges() {
        User user = new User();
        user.setUserId("1");
        user.setUsername("udhyam");

        when(repository.save(any(User.class))).thenReturn(user);

        User saved = service.registerUser(user);

        assertEquals(0, saved.getScore());
        assertTrue(saved.getBadges().isEmpty());
    }

    @Test
    void updateScore_shouldAssignBadgesCorrectly() {
        User user = new User();
        user.setUserId("1");
        user.setUsername("udhyam");

        when(repository.findById("1")).thenReturn(Optional.of(user));
        when(repository.save(any(User.class))).thenReturn(user);

        User updated = service.updateScore("1", 65);

        assertEquals(65, updated.getScore());
        assertTrue(updated.getBadges().contains("Code Master"));
    }

    @Test
    void getUserById_notFound_shouldThrowException() {
        when(repository.findById("99")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> service.getUserById("99"));
    }

    @Test
    void getAllUsers_shouldReturnSortedList() {
        when(repository.findAll(any(Sort.class)))
                .thenReturn(List.of(new User(), new User()));

        List<User> users = service.getAllUsers();

        assertEquals(2, users.size());
    }
}
