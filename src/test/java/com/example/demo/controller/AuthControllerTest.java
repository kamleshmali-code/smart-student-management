package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AuthController.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Test Case 1: Login API should return success message
    @Test
    public void testLoginSuccess() throws Exception {

        mockMvc.perform(get("/api/auth/login"))

                .andExpect(status().isOk())

                .andExpect(content().string("Login Successful!"));
    }

    // Test Case 2: Login API should return HTTP 200
    @Test
    public void testLoginStatusCode() throws Exception {

        mockMvc.perform(get("/api/auth/login"))

                .andExpect(status().isOk());
    }

    // Test Case 3: Login API should return plain text
    @Test
    public void testLoginResponseContent() throws Exception {

        mockMvc.perform(get("/api/auth/login"))

                .andExpect(content().contentTypeCompatibleWith("text/plain"))

                .andExpect(content().string("Login Successful!"));
    }
}