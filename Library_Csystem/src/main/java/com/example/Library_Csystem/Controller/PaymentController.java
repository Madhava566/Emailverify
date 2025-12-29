package com.example.Library_Csystem.Controller;


import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Library_Csystem.Models.Payment;
import com.example.Library_Csystem.Models.Payment.PaymentStatus;
import com.example.Library_Csystem.Repo.PaymentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

	
	private final PaymentRepository paymentRepository;
	 public PaymentController(PaymentRepository paymentRepository) {
	        this.paymentRepository = paymentRepository;
	    }
	 @PostMapping("/payment")
	    @Transactional
	    public ResponseEntity<?> createPayment(@RequestBody Payment payment) {
	        if (payment.getOrderId() == null || payment.getAmount() == null || payment.getUsername() == null) {
	            return ResponseEntity.badRequest().body("Missing required fields");
	        }

	        if (paymentRepository.existsByOrderId(payment.getOrderId())) {
	            return ResponseEntity.badRequest().body("Payment for this order already exists.");
	        }

	        payment.setPaymentStatus(PaymentStatus.PENDING);
	        payment.setPaidAt(Timestamp.from(Instant.now()));
	        Payment saved = paymentRepository.save(payment);
	        return ResponseEntity.ok(saved);
	    }
	 @GetMapping("/{id}")
	    public ResponseEntity<?> getPaymentById(@PathVariable Long id) {
	        Optional<Payment> payment = paymentRepository.findById(id);
	        return payment.map(ResponseEntity::ok)
	                .orElseGet(() -> ResponseEntity.notFound().build());
	    }
	 @GetMapping
	    public ResponseEntity<List<Payment>> getAllPayments() {
	        return ResponseEntity.ok(paymentRepository.findAll());
	    }

	    // GET payments by username
	    @GetMapping("/users/{username}")
	    public ResponseEntity<List<Payment>> getPaymentsByUsername(@PathVariable String username) {
	        List<Payment> payments = paymentRepository.findByUsername(username);
	        return ResponseEntity.ok(payments);
	    }
	 
	
}
