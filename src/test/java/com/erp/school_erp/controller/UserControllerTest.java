package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.erp.school_erp.dto.LoginRequest;
import com.erp.school_erp.dto.LoginResponse;
import com.erp.school_erp.entity.User;
import com.erp.school_erp.service.UserService;

import com.fasterxml.jackson.databind.ObjectMapper;


class UserControllerTest {


    private MockMvc mockMvc;


    @Mock
    private UserService service;


    @InjectMocks
    private UserController controller;


    private ObjectMapper objectMapper;



    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        objectMapper = new ObjectMapper();
    }





    @Test
    void saveUserTest() throws Exception {


        User user = new User();

        user.setUserId(1L);
        user.setUsername("admin");
        user.setPassword("password");
        user.setStatus("Active");



        when(service.saveUser(any(User.class)))
                .thenReturn(user);



        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username")
                .value("admin"));



        verify(service)
                .saveUser(any(User.class));

    }





    @Test
    void getAllUsersTest() throws Exception {


        User user = new User();

        user.setUserId(1L);
        user.setUsername("teacher");



        when(service.getAllUsers())
                .thenReturn(List.of(user));



        mockMvc.perform(get("/users"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllUsers();

    }





    @Test
    void getUserByIdTest() throws Exception {


        User user = new User();

        user.setUserId(1L);
        user.setUsername("student");



        when(service.getUserById(1L))
                .thenReturn(user);



        mockMvc.perform(get("/users/id/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username")
                .value("student"));



        verify(service)
                .getUserById(1L);

    }





    @Test
    void updateUserTest() throws Exception {


        User user = new User();

        user.setUserId(1L);
        user.setUsername("updatedUser");
        user.setStatus("Active");



        when(service.updateUser(eq(1L),
                any(User.class)))
                .thenReturn(user);



        mockMvc.perform(put("/users/id/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username")
                .value("updatedUser"));



        verify(service)
                .updateUser(eq(1L),
                any(User.class));

    }





    @Test
    void deleteUserTest() throws Exception {


        doNothing()
        .when(service)
        .deleteUser(1L);



        mockMvc.perform(delete("/users/id/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("User Deleted Successfully"));



        verify(service)
                .deleteUser(1L);

    }





    @Test
    void loginTest() throws Exception {


        LoginRequest request = new LoginRequest();

        request.setUsername("admin");
        request.setPassword("password");



        LoginResponse response = new LoginResponse();

        response.setToken("jwt-token");



        when(service.loginAndGenerateToken(any(LoginRequest.class)))
                .thenReturn(response);



        mockMvc.perform(post("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token")
                .value("jwt-token"));



        verify(service)
                .loginAndGenerateToken(any(LoginRequest.class));

    }

}