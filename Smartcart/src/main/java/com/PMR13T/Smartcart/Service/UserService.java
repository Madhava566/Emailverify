package com.PMR13T.Smartcart.Service;

import java.util.Optional;

import com.PMR13T.Smartcart.Entity.User;



public interface UserService {
	 String registerUser(User user);
	    String login(String identifier, String password); 
	    Optional<User> getUserByPhone(String phoneNumber);
	    Optional<User> getUserByEmail(String email);
	    Optional<User> getUserByUsername(String username);
	    Optional<User> getUserById(Long id);
	    void deleteUserById(Long id);
	    void deleteUserByPhone(String phoneNumber);
	    void deleteUserByEmail(String email);
	    void deleteUserByUsername(String username);

	    String updateUserById(Long id, User updatedUser);
	    String updateUserByUsername(String username, User updatedUser);
	    String updateUserByPhone(String phoneNumber, User updatedUser);
	    String updateUserByEmail(String email, User updatedUser);


}
