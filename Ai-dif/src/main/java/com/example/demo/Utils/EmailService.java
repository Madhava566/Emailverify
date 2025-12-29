


package com.example.demo.Utils;

import org.springframework.stereotype.Service;

// Assume you are using a mailing library like JavaMailSender
@Service
public class EmailService {

    public String sendVerificationEmail(String email) {
        String otp = generateOTP();
        // Logic to send the email using a mailing service
        return otp;
    }

    private String generateOTP() {
        // Implement OTP generation logic
        return "123456"; // Replace with actual OTP generation logic
    }
}