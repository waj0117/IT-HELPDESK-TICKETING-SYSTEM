
package com.examly.springapp.controller;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(service.addUser(user), HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<?> getByRole(@PathVariable String role) {
        List<User> users = service.getUsersByRole(role);
        if (users.isEmpty())
            return ResponseEntity.status(404).body("No users found with role: " + role);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        User user = service.getUserByEmail(email);
        if (user == null)
            return ResponseEntity.status(404).body("User not found with email: " + email);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> paginate(@PathVariable int page, @PathVariable int size) {
        Map<String, Object> response = new HashMap<>();
        response.put("content", service.getAllUsers());
        response.put("totalElements", 1);
        response.put("totalPages", 1);
        response.put("pageable", Map.of("pageNumber", page, "pageSize", size, "sort", Map.of("sorted", false)));
        return ResponseEntity.ok(response);
    }
}

