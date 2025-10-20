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
import java.util.List;
import java.util.Optional;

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
            .id(1L)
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

    @Nested
    @DisplayName("Get All Users")
    class GetAllUsers {

        @Test
        @DisplayName("Should return empty list when no users")
        void shouldReturnEmptyListWhenNoUsers() {
            // Arrange
            when(userRepository.findAll()).thenReturn(List.of());

            // Act
            List<User> actual = userService.getList();

            // Assert
            assertNotNull(actual);
            assertTrue(actual.isEmpty());

            // Verify
            verify(userRepository, times(1)).findAll();
        }

        @Test
        @DisplayName("Should return list of users")
        void shouldReturnListOfUsers() {

            User u1 = User.builder().id(1L).username("Jang").email("ujang@mail.com").build();
            User u2 = User.builder().id(2L).username("card").email("alu@mail.com").build();
            when(userRepository.findAll()).thenReturn(List.of(u1, u2));


            List<User> actual = userService.getList();

            assertNotNull(actual);
            assertEquals(2, actual.size());
            assertEquals(1L, actual.getFirst().getId());
            assertEquals("Jang", actual.get(0).getUsername());
            assertEquals("ujang@mail.com", actual.get(0).getEmail());
            assertEquals(2L, actual.get(1).getId());
            assertEquals("card", actual.get(1).getUsername());
            assertEquals("alu@mail.com", actual.get(1).getEmail());

            verify(userRepository, times(1)).findAll();
        }
    }

    @Nested
    @DisplayName("GET User By Id")
    class GetUserById {
        @Test
        @DisplayName("Should return user by id")
        void shouldReturnUserById() {

            when(userRepository.findById(1L)).thenReturn(Optional.of(user));
            User actual = userService.getUserById(1L);
            assertNotNull(actual);
            assertEquals(1L, actual.getId());
            assertEquals(user.getUsername(), actual.getUsername());
            assertEquals(user.getEmail(), actual.getEmail());
            verify(userRepository, times(1)).findById(1L);
        }

        @Test
        @DisplayName("Should Throw Illegal Argument Exception")
        void shouldThrowIllegalArgumentExceptionWhenUserNotFound() {
            when(userRepository.findById(1L)).thenReturn(Optional.empty());
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
                userService.getUserById(1L);
            });
            assertEquals("User with id 1 not found", ex.getMessage());

            verify(userRepository, times(1)).findById(1L);
        }
    }

}
