package com.enigmacamp.spring_unit_testing_lab.service;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import com.enigmacamp.spring_unit_testing_lab.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@RequiredArgsConstructor
@Validated
public class UserService {
    private final UserRepository userRepository;
    private final jakarta.validation.Validator validator;

    public User createUser(@Valid User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username is null or empty");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("User with email " + user.getEmail() + " already exists");
        }

        validator.validate(user, Default.class);

        if (!validator.validate(user).isEmpty()) {
            throw new IllegalArgumentException("User is not valid");
        }

        return userRepository.save(user);
    }

    public List<User> getList() {
        return userRepository.findAll();
    }
}

