package com.PMR13T.Smartcart.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.PMR13T.Smartcart.Entity.User;
import com.PMR13T.Smartcart.Repos.UserRepository;


public class UserServiceImpl implements UserService{

	
	  @Autowired
	    private UserRepository userRepository;

	    @Override
	    public String registerUser(User user) {
	        if (userRepository.existsByEmail(user.getEmail())) {
	            return "Email already in use.";
	        }

	        if (user.getPhoneNumbers() == null || user.getPhoneNumbers().isEmpty()) {
	            return "At least one phone number is required.";
	        }

	        if (user.getAddresses() == null || user.getAddresses().isEmpty()) {
	            return "At least one address is required.";
	        }

	        userRepository.save(user);
	        return "User registered successfully.";
	    }


	    @Override
	    public Optional<User> getUserByPhone(String phoneNumber) {
	        List<User> users = userRepository.findByPhoneNumbers(phoneNumber);
	        if (users.size() == 1) {
	            return Optional.of(users.get(0));
	        }
	        return Optional.empty(); // Or handle multiple users as needed
	    }

	    @Override
	    public Optional<User> getUserByEmail(String email) {
	        return userRepository.findByEmail(email);
	    }

	    @Override
	    public Optional<User> getUserByUsername(String username) {
	        return userRepository.findByUsername(username);
	    }

	    @Override
	    public Optional<User> getUserById(Long id) {
	        return userRepository.findById(id);
	    }

	    @Override
	    public void deleteUserById(Long id) {
	        userRepository.deleteById(id);
	    }

	    @Override
	    public void deleteUserByPhone(String phoneNumber) {
	        List<User> users = userRepository.findByPhoneNumbers(phoneNumber);
	        if (users.size() == 1) {
	            userRepository.delete(users.get(0));
	        } else {
	            // Handle no user or multiple users case if needed
	        }
	    }

	    @Override
	    public void deleteUserByEmail(String email) {
	        userRepository.findByEmail(email)
	            .ifPresent(userRepository::delete);
	    }

	    @Override
	    public void deleteUserByUsername(String username) {
	        userRepository.findByUsername(username)
	            .ifPresent(userRepository::delete);
	    }

	    @Override
	    public String updateUserById(Long id, User updatedUser) {
	        return userRepository.findById(id).map(user -> {
	            updateUserFields(user, updatedUser);
	            userRepository.save(user);
	            return "User updated successfully by ID.";
	        }).orElse("User not found with ID: " + id);
	    }

	    @Override
	    public String updateUserByUsername(String username, User updatedUser) {
	        return userRepository.findByUsername(username).map(user -> {
	            updateUserFields(user, updatedUser);
	            userRepository.save(user);
	            return "User updated successfully by username.";
	        }).orElse("User not found with username: " + username);
	    }

	    @Override
	    public String updateUserByPhone(String phoneNumber, User updatedUser) {
	        List<User> users = userRepository.findByPhoneNumbers(phoneNumber);
	        if (users.size() == 1) {
	            User user = users.get(0);
	            updateUserFields(user, updatedUser);
	            userRepository.save(user);
	            return "User updated successfully by phone number.";
	        } else if (users.isEmpty()) {
	            return "User not found with phone number: " + phoneNumber;
	        } else {
	            return "Multiple users found with phone number: " + phoneNumber;
	        }
	    }

	    @Override
	    public String updateUserByEmail(String email, User updatedUser) {
	        return userRepository.findByEmail(email).map(user -> {
	            updateUserFields(user, updatedUser);
	            userRepository.save(user);
	            return "User updated successfully by email.";
	        }).orElse("User not found with email: " + email);
	    }

	    private void updateUserFields(User user, User updatedUser) {
	        if (updatedUser.getUsername() != null) user.setUsername(updatedUser.getUsername());
	        if (updatedUser.getFirstName() != null) user.setFirstName(updatedUser.getFirstName());
	        if (updatedUser.getLastName() != null) user.setLastName(updatedUser.getLastName());
	        if (updatedUser.getEmail() != null) user.setEmail(updatedUser.getEmail());
	        if (updatedUser.getPassword() != null) user.setPassword(updatedUser.getPassword());
	        if (updatedUser.getPhoneNumbers() != null) user.setPhoneNumbers(updatedUser.getPhoneNumbers());
	        if (updatedUser.getAddresses() != null) user.setAddresses(updatedUser.getAddresses());
	    }
	    
	    @Override
	    public String login(String identifier, String password) {
	        // Try login by email
	        Optional<User> userByEmail = userRepository.findByEmailAndPassword(identifier, password);
	        if (userByEmail.isPresent()) {
	            return "Login successful via email.";
	        }

	        // Try login by username
	        Optional<User> userByUsername = userRepository.findByUsernameAndPassword(identifier, password);
	        if (userByUsername.isPresent()) {
	            return "Login successful via username.";
	        }

	        // Try login by phone number
	        List<User> usersByPhone = userRepository.findByPhoneNumbersAndPassword(identifier, password);
	        if (!usersByPhone.isEmpty()) {
	            if (usersByPhone.size() == 1) {
	                return "Login successful via phone number.";
	            } else {
	                return "Multiple users found with the same phone number.";
	            }
	        }

	        return "Invalid credentials.";
	    }
}
