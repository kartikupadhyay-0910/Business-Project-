package com.example.Business.security;

import com.example.Business.entity.Business;
import com.example.Business.repository.BusinessRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final BusinessRepository businessRepository;

    public CustomUserDetailsService(BusinessRepository businessRepository) {
        this.businessRepository = businessRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Business u = businessRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

        // Use Spring Security’s User object (not Boot’s)
        return User.builder()
                .username(u.getEmail())
                .password(u.getApiKey()) // Or encrypted password field
                .disabled(!u.getIsActive())
                .roles("USER")
                .build();
    }
}
