package com.example.lokal.partners.api;

public record BookingConfirmation(
        String status,
        String operator,
        String productCode,
        String productName,
        String price,
        String validUntil,
        String reference,
        String qrCodeSvg) {
}
