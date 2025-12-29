package com.example.Library_Csystem.Repo;

import com.example.Library_Csystem.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmailAndPassword(String email, String password);

    List<User> findByPhoneNumbers(String phone);

    List<User> findByPhoneNumbersAndPassword(String phone, String password);

  
}


