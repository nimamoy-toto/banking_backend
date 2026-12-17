package com.example.banking1.service;

import com.example.banking1.dto.UserRequest;
import com.example.banking1.dto.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);
}