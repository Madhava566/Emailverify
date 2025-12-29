package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.UserEntity;
@Service
public interface UserService {
	


	UserEntity saveUser(UserEntity userEntity);

	List<UserEntity> getAllUsers();

	UserEntity getUserById(Long id);

	UserEntity updateUser(Long id, UserEntity userEntity);

	boolean deleteUser(Long id);

    UserEntity loginUser(String identifier, String password); 
}





