package com.example.handyhirebackend.auth.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    // In-memory OTP store — fine for development; use Redis in production
    private final Map<String, String> otpStore = new ConcurrentHashMap<>();
    private final Random random = new Random();

    public String generateOtp(String email) {
        String otp = String.format("%06d", 100000 + random.nextInt(900000));
        otpStore.put(email, otp);
        // Prints to console — easy to grab during development
        System.out.println("======================================");
        System.out.println("OTP for " + email + " : " + otp);
        System.out.println("======================================");
        return otp;
    }

    public boolean verifyOtp(String email, String otp) {
        String stored = otpStore.get(email);
        if (stored != null && stored.equals(otp)) {
            otpStore.remove(email);
            return true;
        }
        return false;
    }
}
