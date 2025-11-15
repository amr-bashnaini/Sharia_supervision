package com.example.Sharia_supervision.service;

import com.example.Sharia_supervision.entity.User;
import com.example.Sharia_supervision.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.example.Sharia_supervision.dto.UserDTO;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder(); // Initialize password encoder
    }

    // Add new user with hashed password
    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // Update user; hash password if changed
    public User updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setUserName(user.getUserName());
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        existingUser.setStatus(user.getStatus());

        return userRepository.save(existingUser);
    }

    // Delete user by ID
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Convert User entity to DTO (for safe API responses)
    public UserDTO toDTO(User user) {
        return new UserDTO(user.getUserId(), user.getUserName(), user.getStatus());
    }

    // Get all users as DTOs (without exposing passwords)
    public List<UserDTO> getAllUsersDTO() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public boolean login(String userName, String rawPassword) {
        User user = userRepository.findByUserName(userName)
                .orElse(null);

        if (user == null) {
            return false; // user not found
        }

        // Compare raw password with hashed password
        return new BCryptPasswordEncoder().matches(rawPassword, user.getPassword());
    }
}