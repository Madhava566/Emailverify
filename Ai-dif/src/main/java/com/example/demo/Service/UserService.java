

package com.example.demo.Service;


import com.example.demo.DTO.UserDTO;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Utils.EmailService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public UserEntity registerUser(UserDTO userDTO) {
        UserEntity user = new UserEntity();
        // Set fields from userDTO to user entity
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setMobileNumber(userDTO.getMobileNumber());
        user.setPassword(userDTO.getPassword()); // Hash password in production!
        user.setAddress(userDTO.getAddress());
        user.setPincode(userDTO.getPincode());
        return userRepository.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity getUserById(Long id) {
        Optional<UserEntity> user = userRepository.findById(id);
        return user.orElse(null); // Implement better exception handling
    }

    public UserEntity updateUser(Long id, UserDTO userDTO) {
        UserEntity user = getUserById(id);
        // Update user fields with new values from userDTO
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public String signupUser(UserDTO userDTO) {
        // Additional logic to handle OTP verification
        String otp = emailService.sendVerificationEmail(userDTO.getEmail());
        return otp; // Return OTP or success message
    }
}