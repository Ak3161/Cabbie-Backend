package com.example.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Entity.User;
import com.example.Repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User saveUser(User user) {
		return userRepository.save(user);
	}

	public User getUserById(int id) {
		return userRepository.findById(id).orElse(null);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	/**
	 * Properly fetches from DB, updates fields, and persists.
	 * Fix: Old controller looped in-memory but never called save().
	 */
	public User updateUser(int id, User updatedUser) {
		Optional<User> optional = userRepository.findById(id);
		if (optional.isEmpty()) {
			return null;
		}
		User existing = optional.get();
		existing.setName(updatedUser.getName());
		existing.setEmail(updatedUser.getEmail());
		existing.setPhone(updatedUser.getPhone());
		existing.setRole(updatedUser.getRole());
		// Only update password if provided
		if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
			existing.setPassword(updatedUser.getPassword());
		}
		return userRepository.save(existing);
	}

	public boolean deleteUserById(int id) {
		if (!userRepository.existsById(id)) {
			return false;
		}
		userRepository.deleteById(id);
		return true;
	}
}
