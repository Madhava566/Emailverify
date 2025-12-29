package com.Library.Management.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Library.Management.Entity.User;


public interface UserRepo extends JpaRepository<User, Integer> {
	Optional<User> findOneByEmailAndPassword(String email, String password);
    
    boolean existsByEmail(String email);
    boolean existsByMobilenumber(String mobilenumber);
    @Query("SELECT e FROM User e WHERE e.email = :email")
    User findByEmail(String email);
    User findByMobilenumber(String mobilenumber);



}
