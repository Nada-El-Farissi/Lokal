package com.example.lokal.partners;

import com.example.lokal.partners.api.BookPartnerRequest;
import com.example.lokal.partners.api.BookingConfirmation;
import io.fluxzero.sdk.tracking.handling.authentication.NoUserRequired;
import io.fluxzero.sdk.web.ApiDoc;
import io.fluxzero.sdk.web.HandlePost;
import io.fluxzero.sdk.web.Path;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.UUID;

@Component
@Path("/api")
@NoUserRequired
public class PartnersEndpoint {

    @HandlePost("/partners/book")
    @ApiDoc(
            summary = "Simulate partner booking",
            operationId = "bookPartner",
            description = "Demo checkout that returns a confirmed ticket with a QR placeholder.")
    BookingConfirmation book(@ApiDoc(description = "Partner product to book.") BookPartnerRequest request) {
        String reference = "LKL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String productName = request.productName() != null && !request.productName().isBlank()
                ? request.productName()
                : request.productCode();
        String price = request.price() != null && !request.price().isBlank() ? request.price() : "€8.20";

        return new BookingConfirmation(
                "confirmed",
                request.operator(),
                request.productCode(),
                productName,
                price,
                "Valid until end of service · " + LocalDate.now(),
                reference,
                """
                        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 120 120" width="120" height="120">\
                        <rect width="120" height="120" fill="#fff"/>\
                        <rect x="8" y="8" width="16" height="16" fill="#111"/>\
                        <rect x="32" y="8" width="16" height="16" fill="#111"/>\
                        <rect x="56" y="8" width="16" height="16" fill="#fff" stroke="#111"/>\
                        <rect x="80" y="8" width="16" height="16" fill="#111"/>\
                        <rect x="8" y="32" width="16" height="16" fill="#fff" stroke="#111"/>\
                        <rect x="32" y="32" width="16" height="16" fill="#111"/>\
                        <rect x="56" y="32" width="16" height="16" fill="#111"/>\
                        <rect x="80" y="32" width="16" height="16" fill="#fff" stroke="#111"/>\
                        <text x="8" y="110" font-size="10" fill="#111">DEMO QR</text></svg>\
                        """);
    }
}
