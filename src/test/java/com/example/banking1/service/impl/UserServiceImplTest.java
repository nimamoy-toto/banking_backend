package com.example.banking1.service.impl;

import com.example.banking1.dto.UserRequest;
import com.example.banking1.dto.UserResponse;
import com.example.banking1.entity.User;
import com.example.banking1.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserServiceImplTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserServiceImpl userService = new UserServiceImpl(userRepository, passwordEncoder);

    @Test
    void createsUserWithEncodedPasswordAndReturnsSafeResponse() {
        when(userRepository.existsByUsername("alex")).thenReturn(false);
        when(userRepository.existsByEmail("alex@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            user.setId(1L);
            return user;
        });

        UserResponse response = userService.createUser(
                new UserRequest("alex", "Female", "alex@example.com", "pass1234")
        );

        assertEquals(1L, response.id());
        assertEquals("alex", response.username());
        assertEquals("Female", response.sex());
        assertEquals("alex@example.com", response.email());

        var savedUser = org.mockito.ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(savedUser.capture());
        assertTrue(passwordEncoder.matches("pass1234", savedUser.getValue().getPassword()));
        assertFalse(savedUser.getValue().getPassword().equals("pass1234"));
    }

    @Test
    void rejectsDuplicateUsername() {
        when(userRepository.existsByUsername("alex")).thenReturn(true);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> userService.createUser(
                        new UserRequest("alex", "Female", "alex@example.com", "pass1234")
                ));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void rejectsDuplicateEmail() {
        when(userRepository.existsByUsername("alex")).thenReturn(false);
        when(userRepository.existsByEmail("alex@example.com")).thenReturn(true);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> userService.createUser(
                        new UserRequest("alex", "Female", "alex@example.com", "pass1234")
                ));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        verify(userRepository, never()).save(any(User.class));
    }
}