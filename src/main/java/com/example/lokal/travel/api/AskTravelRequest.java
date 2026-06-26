package com.example.lokal.travel.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record AskTravelRequest(
        @NotBlank String question,
        String destination,
        @Positive Integer hoursAvailable,
        String budget,
        String language,
        String beBackBy) {
}
