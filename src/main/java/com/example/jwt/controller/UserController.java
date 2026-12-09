package com.example.jwt.controller;



import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.web.bind.annotation.*;

import com.example.jwt.entity.AuthRequest;
import com.example.jwt.entity.UserInfo;
import com.example.jwt.service.JwtService;
import com.example.jwt.service.UserInfoService;

import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserInfoService service;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    // 1. Initialize the logger for this specific class
    private static final org.slf4j.Logger logger =  LoggerFactory.getLogger(UserController.class);

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @PostMapping("/addNewUser")
    public String addNewUser(@RequestBody UserInfo userInfo) {
        return service.addUser(userInfo);
    }


    // Generate JWT Token
    @PostMapping("/generateToken")
    public ResponseEntity<String> authenticateAndGetToken(
            @RequestBody AuthRequest authRequest) {

        logger.info("JWT authentication request received");

        // Step 1: Authenticate username and password
        Authentication authentication =
                authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                    )
                );

        // Step 2: Check authentication
        if (authentication.isAuthenticated()) {

            // Step 3: Generate JWT token
            String token = jwtService.generateToken(
                    authentication.getName()
            );

            logger.info("JWT token generated successfully");

            // Step 4: Return token
            return ResponseEntity.ok(token);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }
    
 // USER ROLE API
    @GetMapping("/user/userProfile")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public String userProfile() {
        return "Welcome User! You have USER access.";
    }

    // ADMIN ROLE API
    @GetMapping("/admin/adminProfile")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String adminProfile() {
        return "Welcome Admin! You have ADMIN access.";
    }
    
}