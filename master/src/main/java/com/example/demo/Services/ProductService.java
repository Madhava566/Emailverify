package com.example.demo.Services;



import com.example.demo.Entity.ProductEntity;

import java.util.List;

import org.springframework.stereotype.Service;


@Service

public interface ProductService {
    
    ProductEntity createProduct(ProductEntity product);
    
    ProductEntity getProductById(Long id);
    
    List<ProductEntity> getAllProducts();
    
    ProductEntity updateProduct(Long id, ProductEntity product);
    
    void deleteProduct(Long id);
}