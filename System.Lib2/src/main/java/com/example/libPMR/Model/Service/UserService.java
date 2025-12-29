package com.example.libPMR.Model.Service;

import com.example.libPMR.Model.UserEntity;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserEntity createUser(UserEntity user);
    List<UserEntity> getAllUsers();
    Optional<UserEntity> getUserById(Long id);
    UserEntity updateUser(Long id, UserEntity updatedUser);
    void deleteUser(Long id);
}
