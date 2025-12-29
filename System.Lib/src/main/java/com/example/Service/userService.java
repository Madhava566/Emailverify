package com.example.Service;




import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Models.User;
@Service
public interface userService {
    User createUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User updateUser(Long id, User user);
    boolean deleteUser(Long id);

}
