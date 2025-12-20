package org.example.loan_approval_system;
import org.example.loan_approval_system.Model.User;
import org.example.loan_approval_system.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;


@SpringBootApplication
public class LoanApprovalSystemApplication {
    @Autowired
    private PasswordEncoder passwordEncoder;
    public static void main(String[] args) {
        SpringApplication.run(LoanApprovalSystemApplication.class, args);
    }
    @Bean
    CommandLineRunner createAdminUser(UserRepository userRepository) {
        return args -> {
            // Check if the admin user already exists
            if (userRepository.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                // IMPORTANT: Store the ENCRYPTED password
                adminUser.setPassword(passwordEncoder.encode("password123"));
                adminUser.setRoles("ROLE_ADMIN,ROLE_USER");
                userRepository.save(adminUser);
                System.out.println(">>> Created admin user with password: password123 <<<");
            }
        };
    }

}
