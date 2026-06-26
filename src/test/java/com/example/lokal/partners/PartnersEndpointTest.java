package com.example.lokal.partners;

import com.example.lokal.partners.api.BookPartnerRequest;
import com.example.lokal.partners.api.BookingConfirmation;
import io.fluxzero.sdk.test.TestFixture;
import org.junit.jupiter.api.Test;

class PartnersEndpointTest {

    final TestFixture testFixture = TestFixture.create(new PartnersEndpoint());

    @Test
    void bookPartnerTicket() {
        BookPartnerRequest request = new BookPartnerRequest("HTM", "HTM-DAY", "HTM day pass", "€8.20");

        testFixture.whenPost("/api/partners/book", request)
                .expectResult(BookingConfirmation.class)
                .<BookingConfirmation>expectResult(ticket -> "confirmed".equals(ticket.status()));
    }
}
