package com.example.websaga.controller;

import com.example.websaga.modals.User;
import com.example.websaga.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ADMIN → CREATE USER
    @PostMapping("/api/admin/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    // ADMIN → GET ALL USERS
    @GetMapping("/api/admin/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // ADMIN → GET USER BY ID
    @GetMapping("/api/admin/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    // ADMIN → UPDATE USER
    @PutMapping("/api/admin/users/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    // ADMIN → ACTIVATE / DEACTIVATE
    @PutMapping("/api/admin/users/{id}/status")
    public ResponseEntity<String> toggleStatus(@PathVariable Long id) {
        userService.toggleStatus(id);
        return ResponseEntity.ok("User status updated");
    }

    // USER → CHANGE PASSWORD
    @PutMapping("/api/users/change-password")
    public ResponseEntity<String> changePassword(
            @RequestParam String newPassword,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("LOGGED_IN_USER");
        userService.changePassword(loggedUser.getId(), newPassword);
        return ResponseEntity.ok("Password changed successfully");
    }
}
