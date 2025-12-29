package com.example.Library_Csystem.Service;

import java.util.Optional;

import com.example.Library_Csystem.Models.Payment;

public interface PaymentService {

	 Payment createPayment(Payment payment);
	    Optional<Payment> getPaymentById(Long id);
	    boolean paymentExistsByOrderId(Long orderId);
	
	
}
