package com.example.demo.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.ProductEntity;


@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

	ProductEntity save(ProductEntity product);

	Optional<ProductEntity> findById(Long id);

	List<ProductEntity> findAll();

	boolean existsById(Long id);

	void deleteById(Long id);

}
