package com.example.Library_Csystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Library_Csystem.Models.OrderItem;
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
