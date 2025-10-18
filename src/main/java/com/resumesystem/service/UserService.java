package com.resumesystem.service;

import com.resumesystem.dto.RegisterRequest;
import com.resumesystem.dto.LoginRequest;
import com.resumesystem.entity.User;
import com.resumesystem.repository.UserRepository;
import com.resumesystem.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	// ==========================
	// Register new user
	// ==========================
	public User registerUser(RegisterRequest request) {
		User user = new User();
		user.setName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		return userRepository.save(user);
	}

	// ==========================
	// Login user & generate JWT
	// ==========================
	public String loginUser(LoginRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty()) {
			throw new RuntimeException("User not found");
		}

		User user = userOpt.get();
		if (!user.getPassword().equals(request.getPassword())) {
			throw new RuntimeException("Invalid password");
		}

		// Generate JWT token
		return JwtUtil.generateToken(user.getEmail());
	}

	// ==========================
	// Get user by email
	// ==========================
	public Optional<User> getUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	// Get user by ID
	public User getUserById(Long id) {
		Optional<User> userOpt = userRepository.findById(id);
		return userOpt.orElse(null);
	}

	// ==========================
	// Validate token & extract email
	// ==========================
	public String validateTokenAndGetEmail(String token) {
		try {
			return JwtUtil.extractEmail(token);
		} catch (Exception e) {
			throw new RuntimeException("Invalid JWT token");
		}
	}
}
