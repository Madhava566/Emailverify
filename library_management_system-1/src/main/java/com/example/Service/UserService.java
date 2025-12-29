package com.example.Service;




import java.util.List;
import java.util.Optional;

import com.example.Entity.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    void deleteUser(Long id);
    User updateUser(Long id, User updatedUser);
}
