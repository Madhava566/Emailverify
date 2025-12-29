package com.example.Library_Csystem.Service;






import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Library_Csystem.Models.Product;
import com.example.Library_Csystem.Repo.ProductRepository;

import java.util.*;


@Service
public class ProductServiceImpl implements ProductService {
	  @Autowired
	    private ProductRepository productRepository;

	    public Product createProduct(Product product) {
	        return productRepository.save(product);
	    }

	    public List<Product> getAllProducts() {
	        return productRepository.findAll();
	    }

	    public Product getProductById(Long id) {
	        return productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
	    }

	    public Product updateProduct(Long id, Product productDetails) {
	        Product product = getProductById(id);
	        product.setName(productDetails.getName());
	        product.setDescription(productDetails.getDescription());
	        product.setPrice(productDetails.getPrice());
	        product.setStockQuantity(productDetails.getStockQuantity());
	        return productRepository.save(product);
	    }

	    public void deleteProduct(Long id) {
	        Product product = getProductById(id);
	        productRepository.delete(product);
	    }
   
	
	
	
}