package com.example.Library_Csystem.Controller;

import com.example.Library_Csystem.DTO.OrderRequest;
import com.example.Library_Csystem.Models.Order;
import com.example.Library_Csystem.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody OrderRequest orderRequest) {
        try {
            Order order = orderService.placeOrder(orderRequest.getUsername(), orderRequest.getProducts());
            return ResponseEntity.ok(order);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
    @GetMapping("/by-username/{username}")
    public ResponseEntity<?> getOrdersByUsername(@PathVariable String username) {
        try {
            return ResponseEntity.ok(orderService.getOrdersByUsername(username));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    

    
}
