package com.studyplatform.study_platrform.controller;

import com.studyplatform.study_platrform.model.User;
import com.studyplatform.study_platrform.repository.UserRepository;
import com.studyplatform.study_platrform.service.PasswordService;
import com.studyplatform.study_platrform.dto.RegisterRequest;
import com.studyplatform.study_platrform.dto.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordService passwordService;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Не используйте этот метод для регистрации — только для сохранения уже корректных сущностей
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        if (user.getPasswordHash() == null || user.getPasswordHash().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(userRepository.save(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            return ResponseEntity.badRequest().body("Email уже используется");
        }
        String hashedPassword = passwordService.hashPassword(registerRequest.getPassword());
        User user = new User(registerRequest.getName(), registerRequest.getEmail(), hashedPassword);
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail()).orElse(null);
        if (user == null || !passwordService.checkPassword(loginRequest.getPassword(), user.getPasswordHash())) {
            return ResponseEntity.status(401).body("Неверный email или пароль");
        }
        return ResponseEntity.ok(user);
    }
}