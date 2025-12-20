package org.example.loan_approval_system.Config;


import org.example.loan_approval_system.Model.User;
import org.example.loan_approval_system.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import java.util.Arrays;
import java.util.stream.Collectors;


import org.springframework.context.annotation.Configuration;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserRepository userRepository;

    // Bean 1: Define the Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        // We must store passwords in an encrypted format
        return new BCryptPasswordEncoder();
    }

    // Bean 2: Define how to find a user (UserDetailsService)
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            // Fetch the user from the database
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

            // Convert our roles (comma-separated string) into Spring Security authorities
            var authorities = Arrays.stream(user.getRoles().split(","))
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

            // Return a Spring Security User object
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    authorities
            );
        };
    }

    // Bean 3: Define the security rules (the "Firewall")
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF (Cross-Site Request Forgery) - common for stateless APIs
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // Rule 1: Allow anyone to submit a loan
                        .requestMatchers("/api/loans/submit").permitAll()

                        // Rule 2: Only allow users with "ROLE_ADMIN" to access /admin/all
                        .requestMatchers("/api/loans/admin/all").hasRole("ADMIN")

                        // Rule 3: Any other request must be authenticated
                        .anyRequest().authenticated()
                )

                // Use HTTP Basic Authentication (the popup for username/password)
                .httpBasic(basic -> {});

        return http.build();
    }
}
