package com.example.Business.repository;

import com.example.Business.entity.Business;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    // ✅ Find a business by email
    Optional<Business> findByEmail(String email);

    // ✅ Check if a business exists by email
    boolean existsByEmail(String email);

    // ✅ Check if a business exists by mobile number
    boolean existsByMobile(String mobile);
}
