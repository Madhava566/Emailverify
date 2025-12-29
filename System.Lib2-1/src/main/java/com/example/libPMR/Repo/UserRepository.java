package com.example.libPMR.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.libPMR.Model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
