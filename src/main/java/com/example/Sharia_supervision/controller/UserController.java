package com.example.Sharia_supervision.controller;

import com.example.Sharia_supervision.entity.User;
import com.example.Sharia_supervision.security.JwtUtil;
import com.example.Sharia_supervision.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.Sharia_supervision.dto.UserDTO;
import com.example.Sharia_supervision.dto.LoginRequest;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;   // <-- ADD THIS

    // ----- Inject JwtUtil in constructor -----
    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;       // <-- ASSIGN HERE
    }

    // ----------------------- USER CRUD -----------------------

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsersDTO();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(userService::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ----------------------- LOGIN ENDPOINT -----------------------

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        boolean success = userService.login(
                loginRequest.getUserName(),
                loginRequest.getPassword()
        );

        if (!success) {
            return ResponseEntity.status(401).body("Invalid username or password!");
        }

        // <<< FIXED >>> now jwtUtil is available
        String token = jwtUtil.generateToken(loginRequest.getUserName());

        return ResponseEntity.ok(token);
    }
}
