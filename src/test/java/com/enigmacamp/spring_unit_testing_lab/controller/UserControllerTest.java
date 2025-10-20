package com.enigmacamp.spring_unit_testing_lab.controller;

import com.enigmacamp.spring_unit_testing_lab.entity.User;
import com.enigmacamp.spring_unit_testing_lab.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest( UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @Nested
    @DisplayName( "UserController - Positive Case" )
    class Positive {
        @Test
        @DisplayName( "POST Should Create User With Status 200" )
        void createUserWithStatus200 () throws Exception {
            User requestUser = User.builder().username("Mega").email("wati@mail.com").build();

            User responseUser = new User(1L, "Mega", "wati@mail.com");
            when(userService.createUser(any(User.class))).thenReturn(responseUser);

            mockMvc.perform(post("/api/v1/users").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestUser))).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.username").value("Mega")).andExpect(jsonPath("$.email").value("wati@mail.com"));
        }
    }

    @Nested
    @DisplayName( "UserController - Negative Case" )
    class Negative {

        @Test
        @DisplayName( "POST Should return 400 For Invalid Email" )
        void postShouldReturn400ForInvalidEmail () throws Exception {
            User requestUser = User.builder().username("Mega").email("favicon").build();

            User responseUser = new User(1L, "Mega", "wati@mail.com");
            when(userService.createUser(any(User.class))).thenReturn(responseUser);

            mockMvc.perform(post("/api/v1/users")
                                    .contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestUser)))
                   .andExpect(status().isBadRequest());
            verify(userService, never()).createUser(any(User.class));
        }

        @Test
        @DisplayName("Should Return 400 For Null Email")
        void postShouldReturn400ForNullEmail () throws Exception {

        }

    }

    @Nested
    @DisplayName( "Get All Users" )
    class GetUsers {
        @Test
        @DisplayName( "Should return empty list with 200" )
        void shouldReturnEmptyList () throws Exception {
            when(userService.getList()).thenReturn(java.util.List.of());

            mockMvc.perform(get("/api/v1/users"))
                   .andExpect(status().isOk())
                   .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                   .andExpect(jsonPath("$").isArray())
                   .andExpect(jsonPath("$.length()")
                                      .value(0));
        }

        @Test
        @DisplayName( "Should return users with 200" )
        void shouldReturnUsers () throws Exception {
            User u1 = new User(1L, "Ujang", "jang@mail.com");
            User u2 = new User(2L, "Blu", "bul@mail.com");
            when(userService.getList()).thenReturn(List.of(u1, u2));

            mockMvc.perform(get("/api/v1/users"))
                   .andExpect(status().isOk())
                   .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                   .andExpect(jsonPath("$.length()")
                                      .value(2))
                   .andExpect(jsonPath("$[0].id")
                                      .value(1))
                   .andExpect(jsonPath("$[0].name")
                                      .value("Ujang"))
                   .andExpect(jsonPath("$[0].email")
                                      .value("jang@mail.com"))
                   .andExpect(jsonPath("$[1].id")
                                      .value(2))
                   .andExpect(jsonPath("$[1].name")
                                      .value("Blu"))
                   .andExpect(jsonPath("$[1].email")
                                      .value("bul@mail.com"));
        }

    }

    @Nested
    @DisplayName("Get User By Id")
    class GetUserById {
        @Test
        @DisplayName("Should Return 200 with users")
        void shouldReturn200WithUsers () throws Exception {
            User user = new User(1L, "Ujang", "jang@mail.com");

            when(userService.getUserById(1L)).thenReturn(user);
            mockMvc.perform(get("/api/v1/users/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1))
                   .andExpect(jsonPath("$.username").value("Ujang"))
                    .andExpect(jsonPath("$.email").value("jang@mail.com"));
        }

        @Test
        @DisplayName("Should Return 404")
        void shouldReturn404ForInvalidUserId () throws Exception {

            when(userService.getUserById(1L)).thenReturn(null);
            mockMvc.perform(get("/api/v1/users/1"))
                    .andExpect(status().isNotFound());
        }
    }
}
