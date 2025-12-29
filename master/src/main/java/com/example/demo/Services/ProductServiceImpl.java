package com.example.demo.Services;

import com.example.demo.Entity.ProductEntity;
import com.example.demo.Repo.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Create a new product
    @Override
    public ProductEntity createProduct(ProductEntity product) {
        return productRepository.save(product);
    }

    // Get a product by ID
    @Override
    public ProductEntity getProductById(Long id) {
        Optional<ProductEntity> product = productRepository.findById(id);
        return product.orElse(null); // Return null if not found
    }

    // Get all products
    @Override
    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    // Update a product
    @Override
    public ProductEntity updateProduct(Long id, ProductEntity product) {
        if (productRepository.existsById(id)) {
            product.setId(id); // Ensure the ID is set for update
            return productRepository.save(product);
        }
        return null; // Return null if the product does not exist
    }

    // Delete a product
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}