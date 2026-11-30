package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
public class SecurityTestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // TEST 1: Public API without login
    @Test
    public void testPublicHello() throws Exception {

        mockMvc.perform(get("/api/public/hello"))

                .andExpect(status().isOk())

                .andExpect(content().string(
                        "Welcome! Anyone can access."));
    }

    // TEST 2: Student API without login
    @Test
    public void testStudentWithoutLogin() throws Exception {

        mockMvc.perform(get("/api/students/hello"))

                .andExpect(status().isUnauthorized());
    }

    // TEST 3: Student API with STUDENT role
    @Test
    @WithMockUser(username = "rahul", roles = {"STUDENT"})
    public void testStudentWithLogin() throws Exception {

        mockMvc.perform(get("/api/students/hello"))

                .andExpect(status().isOk())

                .andExpect(content().string(
                        "Welcome! You are logged in."));
    }

    // TEST 4: Admin API without login
    @Test
    public void testAdminWithoutLogin() throws Exception {

        mockMvc.perform(get("/api/admin/hello"))

                .andExpect(status().isUnauthorized());
    }

    // TEST 5: Admin API with ADMIN role
    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testAdminWithLogin() throws Exception {

        mockMvc.perform(get("/api/admin/hello"))

                .andExpect(status().isOk())

                .andExpect(content().string(
                        "Welcome Admin!"));
    }

    // TEST 6: Student trying to access Admin API
    @Test
    @WithMockUser(username = "rahul", roles = {"STUDENT"})
    public void testStudentCannotAccessAdmin() throws Exception {

        mockMvc.perform(get("/api/admin/hello"))

                .andExpect(status().isForbidden());
    }
}