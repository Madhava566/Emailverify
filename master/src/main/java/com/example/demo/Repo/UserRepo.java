



package com.example.demo.Repo;

import com.example.demo.Entity.UserEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {
	
	  Optional<UserEntity> findByEmail(String email);
	  Optional<UserEntity> findByPhoneNumber(String phoneNumber); 
	}