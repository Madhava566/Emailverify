package com.example.Library_Csystem.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Library_Csystem.Models.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	boolean existsByOrderId(Long orderId);

	List<Payment> findByUsername(String username);

}
