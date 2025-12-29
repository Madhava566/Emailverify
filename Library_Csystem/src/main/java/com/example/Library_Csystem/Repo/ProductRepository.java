package com.example.Library_Csystem.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Library_Csystem.Models.Product;
import com.example.Library_Csystem.Models.User;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Long> {

	Product save(Product product);

	List<Product> findAll();

	void delete(Product product);

	Optional<Product> findById(Long id);

	Optional<User> findByName(String productName);

	void save(User product);

	List<Product> findByNameIn(List<String> productNames);

	
}