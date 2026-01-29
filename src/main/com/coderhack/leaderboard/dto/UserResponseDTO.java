package com.coderhack.leaderboard.dto;

import java.util.Set;

public class UserResponseDTO {

    private String userId;
    private String username;
    private int score;
    private Set<String> badges;

    public UserResponseDTO(String userId, String username, int score, Set<String> badges) {
        this.userId = userId;
        this.username = username;
        this.score = score;
        this.badges = badges;
    }

    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public int getScore() { return score; }
    public Set<String> getBadges() { return badges; }
}