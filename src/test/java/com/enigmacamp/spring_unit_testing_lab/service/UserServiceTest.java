package com.enigmacamp.spring_unit_testing_lab.service;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import com.enigmacamp.spring_unit_testing_lab.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith( MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private jakarta.validation.Validator validator;

    @InjectMocks
    private UserService userService;

    User user = User.builder()
                    .username("Mega")
                    .email("wati@mail.com")
                    .build();

    @Nested
    @DisplayName("UserService - Positive Case")
    class PositiveCaseTests {

        @Test
        @DisplayName("Should Create user Successfully")
        void shouldCreateUserSuccessfully() {
            when(validator.validate(any(User.class), any())).thenReturn(Collections.emptySet());
            when(userRepository.existsByEmail(user.getEmail())).thenReturn(false);
            when(userRepository.save(any(User.class))).thenReturn(user);

            User actual = userService.createUser(user);

            assertNull(actual.getId());
            assertEquals(user.getUsername(), actual.getUsername());
            assertEquals(user.getEmail(), actual.getEmail());

            verify(userRepository, times(1)).existsByEmail(user.getEmail());
            verify(userRepository, times(1)).save(any(User.class));

        }
    }

    @Nested
    @DisplayName("UserService - Negative Case")
    class NegativeCaseTests {
        @Test
        @DisplayName("Should Throw IllegalArgumentException for Duplicate Email")
        void shouldThrowIllegalArgumentExceptionForDuplicateEmail() {
            User dupEmail = User.builder()
                    .username("Mak")
                                .email("wati@mail.com")
                                .build();

            when(userRepository.existsByEmail(dupEmail.getEmail())).thenReturn(true); // 1x

            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
                userService.createUser(dupEmail);
            });
            assertEquals("User with email wati@mail.com already exists", ex.getMessage());

            verify(userRepository, times(1)).existsByEmail(dupEmail.getEmail());
            verify(userRepository, never()).save(any(User.class));

        }
    }
}
