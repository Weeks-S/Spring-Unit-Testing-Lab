package com.enigmacamp.spring_unit_testing_lab.controller;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import com.enigmacamp.spring_unit_testing_lab.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/v1/users")
@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody User user) {
        try{
            return ResponseEntity.ok(userService.createUser(user));
        } catch(Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(userService.getList());
    }
}
