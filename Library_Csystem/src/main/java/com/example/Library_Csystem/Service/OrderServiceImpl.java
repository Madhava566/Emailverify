package com.example.Library_Csystem.Service;

import com.example.Library_Csystem.DTO.OrderRequest;
import com.example.Library_Csystem.Models.*;
import com.example.Library_Csystem.Repo.OrderRepository;
import com.example.Library_Csystem.Repo.ProductRepository;
import com.example.Library_Csystem.Repo.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    @Transactional
    public Order placeOrder(String username, List<OrderRequest.ProductOrder> productOrders) {

        // Step 1: Validate User
        User user = getUserByUsername(username);

        // Step 2: Fetch and validate products
        Map<String, Product> productMap = fetchProductsByNames(productOrders);

        // Step 3: Create Order instance
        Order order = new Order.Builder()
                .userId(user.getId())
                .username(user.getUsername())
                .totalAmount(BigDecimal.ZERO) // placeholder, will update after calculating
                .build();

        // Step 4: Build OrderItems and calculate total
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderRequest.ProductOrder productOrder : productOrders) {
            Product product = productMap.get(productOrder.getProductName());

            if (product == null) {
                throw new RuntimeException("Product not found: " + productOrder.getProductName());
            }

            if (product.getStockQuantity() < productOrder.getQuantity()) {
                throw new RuntimeException("Not enough stock for: " + product.getName());
            }

            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(productOrder.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);

            // Create OrderItem and set parent order
            OrderItem orderItem = OrderItem.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .quantity(productOrder.getQuantity())
                    .price(product.getPrice())
                    .order(order) // ✅ Important: Set the parent order
                    .build();

            orderItems.add(orderItem);

            // Update product stock
            product.setStockQuantity(product.getStockQuantity() - productOrder.getQuantity());
            productRepository.save(product);
        }

        // Step 5: Finalize order details and save
        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);

        // Only one save call is needed due to CascadeType.ALL
        return orderRepository.save(order);
    }

    // Helper: Fetch User
    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    // Helper: Fetch Products by Names
    private Map<String, Product> fetchProductsByNames(List<OrderRequest.ProductOrder> productOrders) {
        List<String> productNames = productOrders.stream()
                .map(OrderRequest.ProductOrder::getProductName)
                .distinct()
                .collect(Collectors.toList());

        List<Product> products = productRepository.findByNameIn(productNames);

        return products.stream()
                .collect(Collectors.toMap(Product::getName, product -> product));
    }
    @Override
    public List<Order> getOrdersByUsername(String username) {
        return orderRepository.findByUsername(username);
    }

   

    
    
    
    
    
    
    
}
