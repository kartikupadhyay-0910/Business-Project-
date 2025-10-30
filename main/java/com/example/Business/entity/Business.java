package com.example.Business.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "business")
@Data                      // ✅ Auto-generates getters, setters, toString, equals, hashCode
@Builder                   // ✅ Enables builder() method
@NoArgsConstructor          // ✅ Required by JPA
@AllArgsConstructor          // ✅ Makes builder + constructor work together
public class Business {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long businessId;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false)
    private String ownerName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String mobile;

    private String chatbotUrl;
    private String apiKey;
    private Boolean isActive = true;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
