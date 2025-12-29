package com.example.Library_Csystem.DTO;

import java.util.List;

public class OrderRequest {
    private String username;
    private List<ProductOrder> products;

    // No-arg constructor
    public OrderRequest() {
    }

    // All-args constructor
    public OrderRequest(String username, List<ProductOrder> products) {
        this.username = username;
        this.products = products;
    }

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<ProductOrder> getProducts() {
        return products;
    }

    public void setProducts(List<ProductOrder> products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "OrderRequest{" +
                "username='" + username + '\'' +
                ", products=" + products +
                '}';
    }

    public static class ProductOrder {
        private String productName;
        private int quantity;

        // No-arg constructor
        public ProductOrder() {
        }

        // All-args constructor
        public ProductOrder(String productName, int quantity) {
            this.productName = productName;
            this.quantity = quantity;
        }

        // Getters and setters
        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        @Override
        public String toString() {
            return "ProductOrder{" +
                    "productName='" + productName + '\'' +
                    ", quantity=" + quantity +
                    '}';
        }
    }
}
