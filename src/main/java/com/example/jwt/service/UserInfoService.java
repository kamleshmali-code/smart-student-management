package com.example.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.jwt.entity.UserInfo;
import com.example.jwt.repo.UserInfoRepository;

import java.util.Optional;

@Service
public class UserInfoService implements UserDetailsService {

	private final UserInfoRepository repository;
	private final PasswordEncoder encoder;

	@Autowired
	public UserInfoService(UserInfoRepository repository, PasswordEncoder encoder) {
		this.repository = repository;
		this.encoder = encoder;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		UserInfo user = repository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

		return new UserInfoDetails(user);
	}

	public String addUser(UserInfo userInfo) {

		// 1. Check email
		if (repository.findByEmail(userInfo.getEmail()).isPresent()) {
			return "Email already registered!";
		}

		// 2. Encrypt password using BCrypt
		userInfo.setPassword(encoder.encode(userInfo.getPassword()));

		// 3. Save user in database
		repository.save(userInfo);

		// 4. Return success message
		return "User added successfully!";
	}

}