package com.example.lokal.partners.api;

import jakarta.validation.constraints.NotBlank;

public record BookPartnerRequest(
        @NotBlank String operator,
        @NotBlank String productCode,
        String productName,
        String price) {
}
