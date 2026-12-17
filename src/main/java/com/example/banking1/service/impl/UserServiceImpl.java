package com.example.banking1.service.impl;

import com.example.banking1.dto.UserRequest;
import com.example.banking1.dto.UserResponse;
import com.example.banking1.entity.User;
import com.example.banking1.repository.UserRepository;
import com.example.banking1.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        if (userRepository.existsByUsername(userRequest.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already in use");
        }
        if (userRepository.existsByEmail(userRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already in use");
        }

        User user = new User(
                userRequest.username(),
                userRequest.sex(),
                userRequest.email(),
                passwordEncoder.encode(userRequest.password())
        );
        return UserResponse.fromUser(userRepository.save(user));
    }
}