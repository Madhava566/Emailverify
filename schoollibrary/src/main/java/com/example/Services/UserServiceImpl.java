package com.example.Services;


import com.example.Entity.Userlibrary;
import com.example.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserServices {

    @Autowired
    private UserRepo userRepo;

    @Override
    public Userlibrary createUser(Userlibrary userlibrary) {
        return userRepo.save(userlibrary);  // Saving user to database
    }

    @Override
    public List<Userlibrary> getAllUsers() {
        return userRepo.findAll();  // Fetch all users
    }

    @Override
    public Optional<Userlibrary> getUserById(int userId) {
        return userRepo.findById(userId);  // Fetch user by ID
    }

    @Override
    public Userlibrary updateUser(Userlibrary userlibrary) {
        return userRepo.save(userlibrary);  // Update user in the database
    }

    @Override
    public void deleteUser(int userId) {
        userRepo.deleteById(userId);  // Delete user by ID
    }
}
