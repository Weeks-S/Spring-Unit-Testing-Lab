package com.enigmacamp.spring_unit_testing_lab.controller;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import com.enigmacamp.spring_unit_testing_lab.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest( UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;


    @Nested
    @DisplayName("UserController - Positive Case")
    class Positive {
        @Test
        @DisplayName("POST Should Create User With Status 200")
        void createUserWithStatus200() throws Exception {
            User requestUser = User.builder()
                            .username("Mega")
                            .email("wati@mail.com")
                            .build();

            User responseUser = new User(1L, "Mega", "wati@mail.com");
            when(userService.createUser(any(User.class))).thenReturn(responseUser);

            mockMvc.perform(post("/api/v1/users")
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .content(objectMapper.writeValueAsString(requestUser)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.username").value("Mega"))
                    .andExpect(jsonPath("$.email").value("wati@mail.com"));


        }
    }

    @Nested
    @DisplayName("UserController - Negative Case")
    class Negative {

        @Test
        @DisplayName("POST Should return 400 For Invalid Email")
        void postShouldReturn400ForInvalidEmail() throws Exception {
            User requestUser = User.builder()
                                   .username("Mega")
                                   .email("favicon")
                                   .build();

            User responseUser = new User(1L, "Mega", "wati@mail.com");
            when(userService.createUser(any(User.class))).thenReturn(responseUser);

            mockMvc.perform(post("/api/v1/users")
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .content(objectMapper.writeValueAsString(requestUser)))
                   .andExpect(status().isBadRequest())
                   .andExpect(jsonPath("$.id").value(1));
        }
    }
}
