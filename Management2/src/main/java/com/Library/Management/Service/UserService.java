package com.Library.Management.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Library.Management.DTO.LoginDTO;
import com.Library.Management.DTO.UserDTO;
import com.Library.Management.Entity.User;
import com.Library.Management.Repo.UserRepo;
import com.Library.Management.response.LoginResponse;

@Service
public class  UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String addUser(UserDTO userDTO) {
        User user = new User(
                userDTO.getUserid(),
                userDTO.getUsername(),
                userDTO.getEmail(),
                userDTO.getFirstname(),
                userDTO.getLastname(),
                userDTO.getMobilenumber(),
                userDTO.getCity(),
                passwordEncoder.encode(userDTO.getPassword())
        );
        userRepo.save(user);
        return user.getUsername();
    }

    public LoginResponse loginUser(LoginDTO loginDTO) {
        String email = loginDTO.getEmail();
        String password = loginDTO.getPassword();

        User user = userRepo.findByEmail(email);
        if (user != null) {
            String encodedPassword = user.getPassword();
            boolean isPwdRight = passwordEncoder.matches(password, encodedPassword);
            if (isPwdRight) {
                UserDTO userDTO = convertEntityToDTO(user);
                return new LoginResponse("Login Success", userDTO);
            } else {
                return new LoginResponse("Password Not Match", null);
            }
        } else {
            return new LoginResponse("Identifier not exists", null);
        }
    }

    // Helper method to convert User entity to UserDTO
    private UserDTO convertEntityToDTO(User user) {
        return new UserDTO(
            user.getUserid(),
            user.getUsername(),
            user.getEmail(),
            user.getFirstname(),
            user.getLastname(),
            user.getMobilenumber(),
            user.getCity(),
            null  // Password is not included for security reasons
        );
    }

    
    public List<UserDTO> findAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream()
                .map(user -> new UserDTO(
                        user.getUserid(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getFirstname(),
                        user.getLastname(),
                        user.getMobilenumber(),
                        user.getCity(),
                        null  // Password is not included in the response
                ))
                .collect(Collectors.toList());
    }

   
    public boolean isEmailAlreadyRegistered(String email) {
        return userRepo.existsByEmail(email);
    }

    
    public boolean isMobilenumberAlreadyRegistered(String mobilenumber) {
        return userRepo.existsByMobilenumber(mobilenumber);
    }

    
    public UserDTO findUserById(int userid) {
        Optional<User> optionalUser = userRepo.findById(userid);

        return optionalUser.map(user -> new UserDTO(
                user.getUserid(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstname(),
                user.getLastname(),
                user.getMobilenumber(),
                user.getCity(),
                null  // Password is not included in the response
        )).orElse(null);
    }

    
    public void deleteAllUsers() {
        userRepo.deleteAll();
    }

    
    public void updateUserDetails(int userId, UserDTO updatedDetails) {
        Optional<User> optionalUser = userRepo.findById(userId);

        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();

            // Update the existing user with the new data
            if (updatedDetails.getUsername() != null) {
                existingUser.setUsername(updatedDetails.getUsername());
            }

            if (updatedDetails.getEmail() != null) {
                existingUser.setEmail(updatedDetails.getEmail());
            }

            if (updatedDetails.getFirstname() != null) {
                existingUser.setFirstname(updatedDetails.getFirstname());
            }

            if (updatedDetails.getLastname() != null) {
                existingUser.setLastname(updatedDetails.getLastname());
            }

            if (updatedDetails.getMobilenumber() != null) {
                existingUser.setMobilenumber(updatedDetails.getMobilenumber());
            }

            if (updatedDetails.getCity() != null) {
                existingUser.setCity(updatedDetails.getCity());
            }

            // Update the password if provided in the DTO
            if (updatedDetails.getPassword() != null && !updatedDetails.getPassword().isEmpty()) {
                existingUser.setPassword(passwordEncoder.encode(updatedDetails.getPassword()));
            }

            // Save the updated entity
            userRepo.save(existingUser);
        }
    }

    
    
}
