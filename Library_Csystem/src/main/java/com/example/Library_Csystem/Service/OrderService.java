package com.example.Library_Csystem.Service;

import com.example.Library_Csystem.DTO.OrderRequest;
import com.example.Library_Csystem.Models.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(String username, List<OrderRequest.ProductOrder> products);
    
    List<Order> getOrdersByUsername(String username);

}
