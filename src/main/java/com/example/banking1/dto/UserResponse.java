package com.example.banking1.dto;

import com.example.banking1.entity.User;

public record UserResponse(Long id, String username, String sex, String email) {

    public static UserResponse fromUser(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getSex(), user.getEmail());
    }
}