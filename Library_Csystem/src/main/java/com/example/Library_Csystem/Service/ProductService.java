package com.example.Library_Csystem.Service;

import java.util.List;


import com.example.Library_Csystem.Models.Product;

public interface ProductService {
	  Product createProduct(Product product);
	    List<Product> getAllProducts();
	    Product getProductById(Long id);
	    Product updateProduct(Long id, Product product);
	    void deleteProduct(Long id);
}
