package com.example.Controller;

import com.example.Entity.Userlibrary;
import com.example.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")  // Base URL for user-related operations
public class SchoollibraryController {

    @Autowired
    private UserServices userServices;

    // Create user
    @PostMapping("/create")
    public ResponseEntity<Userlibrary> createUser(@RequestBody Userlibrary userlibrary) {
        Userlibrary savedUser = userServices.createUser(userlibrary);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Get all users
    @GetMapping("/all")
    public ResponseEntity<List<Userlibrary>> getAllUsers() {
        List<Userlibrary> users = userServices.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<Userlibrary> getUserById(@PathVariable("id") int userId) {
        Optional<Userlibrary> user = userServices.getUserById(userId);
        if (user.isPresent()) {
            return new ResponseEntity<>(user.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Update user
    @PutMapping("/update/{id}")
    public ResponseEntity<Userlibrary> updateUser(@PathVariable("id") int userId, @RequestBody Userlibrary userlibrary) {
        Optional<Userlibrary> existingUser = userServices.getUserById(userId);
        if (existingUser.isPresent()) {
            userlibrary.setUserid(userId);  // ensure the ID is not changed
            Userlibrary updatedUser = userServices.updateUser(userlibrary);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete user
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable("id") int userId) {
        try {
            userServices.deleteUser(userId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);  // success without a body
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
