package com.example.demo.controller;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.repo.AppUserRepository;

@WebMvcTest(AuthController.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Create mock repository
    @MockitoBean
    private AppUserRepository repository;

    // Test Case 1: Check login response
    @Test
    public void testLoginSuccess() throws Exception {

        mockMvc.perform(get("/api/auth/login"))
                .andExpect(status().isOk())
                .andExpect(content().string("Login Successful!"));
    }

    // Test Case 2: Check HTTP status
    @Test
    public void testLoginStatusCode() throws Exception {

        mockMvc.perform(get("/api/auth/login"))
                .andExpect(status().isOk());
    }

    // Test Case 3: Check response content type
    @Test
    public void testLoginResponseContent() throws Exception {

        mockMvc.perform(get("/api/auth/login"))
                .andExpect(content()
                .contentTypeCompatibleWith("text/plain"))
                .andExpect(content().string("Login Successful!"));
    }
}