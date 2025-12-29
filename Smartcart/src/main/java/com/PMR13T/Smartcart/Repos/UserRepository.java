package com.PMR13T.Smartcart.Repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.PMR13T.Smartcart.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	boolean existsByEmail(String email);

	List<User> findByPhoneNumbers(String phoneNumber);

	Optional<User> findByEmail(String email);

	Optional<User> findByUsername(String username);

	Optional<User> findByEmailAndPassword(String identifier, String password);

	Optional<User> findByUsernameAndPassword(String identifier, String password);

	List<User> findByPhoneNumbersAndPassword(String identifier, String password);

}
