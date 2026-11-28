package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.AppUser;
import com.example.demo.repo.AppUserRepository;
@SpringBootApplication
public class Demo2Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo2Application.class, args);
	}
	
	@Bean
	CommandLineRunner createAdmin(
	        AppUserRepository repository,
	        PasswordEncoder encoder) {

	    return args -> {

	        if (!repository.existsByUsername("admin")) {

	            AppUser admin = new AppUser();

	            admin.setUsername("admin");
	            admin.setPassword(
	                encoder.encode("admin123")
	            );
	            admin.setRole("ADMIN");

	            repository.save(admin);

	            System.out.println("Admin Created!");
	        }
	    };
	}

}
