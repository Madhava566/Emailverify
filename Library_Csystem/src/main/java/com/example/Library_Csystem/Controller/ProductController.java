package com.example.Library_Csystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Library_Csystem.Models.Product;
import com.example.Library_Csystem.Service.ProductService;

@RestController
@RequestMapping("/api/products")

public class ProductController {

	
	 @Autowired
	    private ProductService productService;

	    // Create a new product
	    @PostMapping("/register/product")
	    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
	        Product created = productService.createProduct(product);
	        return ResponseEntity.ok(created);
	    }

	    // Get all products
	    @GetMapping("/all")
	    public ResponseEntity<List<Product>> getAllProducts() {
	        List<Product> products = productService.getAllProducts();
	        return ResponseEntity.ok(products);
	    }

	    // Get product by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
	        Product product = productService.getProductById(id);
	        return ResponseEntity.ok(product);
	    }

	    // Update product by ID
	    @PutMapping("/{id}")
	    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
	        Product updated = productService.updateProduct(id, productDetails);
	        return ResponseEntity.ok(updated);
	    }

	  
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
	        productService.deleteProduct(id);
	        return ResponseEntity.noContent().build();
	    }
	
	
}