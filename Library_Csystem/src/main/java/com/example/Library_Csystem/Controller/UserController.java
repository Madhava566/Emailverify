package com.example.Library_Csystem.Controller;

import com.example.Library_Csystem.Models.User;
import com.example.Library_Csystem.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ---------------- Register ----------------
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // ---------------- Login ----------------
    @PostMapping("/login")
    public String login(@RequestParam String identifier, @RequestParam String password) {
        return userService.login(identifier, password);
    }

    // ---------------- Get by ID ----------------
    @GetMapping("/{id}")
    public Object getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // ---------------- Pagination ----------------
    @GetMapping
    public Page<User> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return userService.getAllUsers(page, size);
    }

    // ---------------- Update by ID ----------------
    @PutMapping("/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUserById(id, user);
    }

    // ---------------- Delete by ID ----------------
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "User deleted successfully.";
    }
}
