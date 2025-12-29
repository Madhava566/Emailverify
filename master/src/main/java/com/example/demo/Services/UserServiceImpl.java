



package com.example.demo.Services;

import com.example.demo.Entity.UserEntity;
import com.example.demo.Repo.UserRepo; // Don't forget to implement this
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

	
	
	
	  @Autowired
	   
    private final UserRepo userRepo;

    @Autowired
    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    
    @Override
    public UserEntity loginUser(String identifier, String password) {
        Optional<UserEntity> userOptional;

        // Try to find user by email
        userOptional = userRepo.findByEmail(identifier);

        // If user is not found, try to find user by phone number
        if (!userOptional.isPresent()) {
            userOptional = userRepo.findByPhoneNumber(identifier);
        }

        // If user found, validate password
        if (userOptional.isPresent()) {
            UserEntity user = userOptional.get();
            if (user.getPassword().equals(password)) { // Ensure to hash passwords in real applications
                return user; // Return user if password matches
            }
        }

        return null; // Return null if login fails
    }
    
    
    

    @Override
    public UserEntity saveUser(UserEntity userEntity) {
        return userRepo.save(userEntity);
    }

    @Override
    public UserEntity getUserById(Long id) {
        Optional<UserEntity> optionalUser = userRepo.findById(id);
        return optionalUser.orElse(null);
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public UserEntity updateUser(Long id, UserEntity userEntity) {
        if (!userRepo.existsById(id)) {
            return null;
        }
        userEntity.setId(id);
        return userRepo.save(userEntity);
    }

    @Override
    public boolean deleteUser(Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }
}