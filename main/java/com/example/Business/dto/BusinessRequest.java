package com.example.Business.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BusinessRequest {
    @NotBlank
    private String businessName;
    @NotBlank
    private String ownerName;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Pattern(regexp = "^[0-9]{10,15}$", message = "mobile must be numeric and 10-15 digits")
    private String mobile;
    private String chatbotUrl;
    private String apiKey;
}
