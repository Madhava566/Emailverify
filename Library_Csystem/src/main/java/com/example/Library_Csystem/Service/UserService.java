package com.example.Library_Csystem.Service;

import com.example.Library_Csystem.Models.User;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface UserService {

    String registerUser(User user);

    String login(String identifier, String password);

    Optional<User> getUserByPhone(String phone);

    Optional<User> getUserByEmail(String email);

    Optional<User> getUserByUsername(String username);

    Optional<User> getUserById(Long id);

    void deleteUserById(Long id);

    void deleteUserByPhone(String phone);

    void deleteUserByEmail(String email);

    void deleteUserByUsername(String username);

    String updateUserById(Long id, User user);

    String updateUserByUsername(String username, User user);

    String updateUserByPhone(String phone, User user);

    String updateUserByEmail(String email, User user);

    // Pagination method
    Page<User> getAllUsers(int page, int size);
}
