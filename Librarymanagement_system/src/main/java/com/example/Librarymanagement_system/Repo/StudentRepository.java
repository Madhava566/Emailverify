package com.example.Librarymanagement_system.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Librarymanagement_system.Models.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	 Optional<Student> findByEmail(String email);

	  
	    Optional<Student> findByPhoneNumber(String phoneNumber);
}

