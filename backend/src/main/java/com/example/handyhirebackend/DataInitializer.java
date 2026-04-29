package com.example.handyhirebackend;

import com.example.handyhirebackend.auth.model.User;
import com.example.handyhirebackend.auth.repository.UserRepository;
import com.example.handyhirebackend.provider.model.ProviderProfile;
import com.example.handyhirebackend.provider.repository.ProviderProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * Seeds the in-memory H2 database with test accounts on every startup.
 *
 * Test credentials
 * ────────────────
 *  Admin   :  admin@handyhire.com   / admin123
 *  Customer:  customer@test.com     / test123
 *  Provider:  provider@test.com     / test123  (pre-approved)
 *
 * NOTE: These are plain-text passwords suitable for development only.
 *       Add BCrypt hashing before production deployment.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private ProviderProfileRepository providerProfileRepository;

    @Override
    public void run(String... args) {

        // Admin
        if (!userRepository.existsByEmail("admin@handyhire.com")) {
            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@handyhire.com");
            admin.setPassword("admin123");
            admin.setRoles(Set.of("ADMIN"));
            admin.setVerified(true);
            userRepository.save(admin);
        }

        // Test customer
        if (!userRepository.existsByEmail("customer@test.com")) {
            User customer = new User();
            customer.setName("Alex Johnson");
            customer.setEmail("customer@test.com");
            customer.setPassword("test123");
            customer.setRoles(Set.of("CUSTOMER"));
            customer.setVerified(true);
            userRepository.save(customer);
        }

        // Test provider (pre-approved so they can log in immediately)
        if (!userRepository.existsByEmail("provider@test.com")) {
            User provider = new User();
            provider.setName("Kasun Perera");
            provider.setEmail("provider@test.com");
            provider.setPassword("test123");
            provider.setRoles(Set.of("PROVIDER"));
            provider.setVerified(true);
            User saved = userRepository.save(provider);

            ProviderProfile profile = new ProviderProfile();
            profile.setUserId(saved.getId());
            profile.setProfession("Plumbing");
            profile.setYearsOfExperience(5);
            profile.setSkills("Plumbing, Pipe Repair, Installation");
            profile.setLocation("Colombo");
            profile.setVerificationStatus("APPROVED");
            profile.setAverageRating(4.7);
            profile.setTotalJobsCompleted(42);
            providerProfileRepository.save(profile);
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  HandyHire backend started on port 8080");
        System.out.println("  H2 console: http://localhost:8080/h2-console");
        System.out.println("  Test accounts seeded:");
        System.out.println("    Admin   : admin@handyhire.com / admin123");
        System.out.println("    Customer: customer@test.com   / test123");
        System.out.println("    Provider: provider@test.com   / test123");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}
