package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "hello Controller", description = "testing endpoint for Hello controller")
public class HelloController {
	
	@GetMapping
	String hello() {
		return "First Spring boot Application....!";
	}
	
	@GetMapping("/student")
	String students() {
		return " I am student of this college....!";
	}
	
	@GetMapping("/collge")
	String collge() {
		return " my first College of this....!";
	}
	
	@Value("${app.message}")
    private String message;

    @Value("${spring.profiles.active:default}")
    private String profile;

    @GetMapping("/")
    public String helloWorld() {
 
        return message;
    }

    @GetMapping("/profile")
    public String getProfile() {

        return "Active Profile: " + profile;
    }
	
}
