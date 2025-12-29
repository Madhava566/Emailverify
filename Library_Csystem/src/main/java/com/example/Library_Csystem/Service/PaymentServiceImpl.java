package com.example.Library_Csystem.Service;

import java.security.Timestamp;
import java.time.Instant;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Library_Csystem.Models.Payment;
import com.example.Library_Csystem.Repo.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
	
	 private final PaymentRepository paymentRepository;

	 public PaymentServiceImpl(PaymentRepository paymentRepository) {
	        this.paymentRepository = paymentRepository;
	    }
	 
	  @Override
	    public Payment createPayment(Payment payment) {
	        payment.setPaymentStatus(Payment.PaymentStatus.PENDING);
	        payment.setPaidAt(java.sql.Timestamp.from(Instant.now())); // Also fixed the Timestamp import
	        return paymentRepository.save(payment);
	    }
	    @Override
	    public Optional<Payment> getPaymentById(Long id) {
	        return paymentRepository.findById(id);
	    }

	    @Override
	    public boolean paymentExistsByOrderId(Long orderId) {
	        return paymentRepository.existsByOrderId(orderId);
	    }

}
