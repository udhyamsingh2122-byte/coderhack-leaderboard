package com.coderhack.leaderboard.dto;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {

    @NotBlank
    private String userId;

    @NotBlank
    private String username;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}