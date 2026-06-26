package com.example.lokal.travel;

import com.example.lokal.travel.api.AskTravelRequest;
import com.example.lokal.travel.api.TravelPlanResponse;
import io.fluxzero.sdk.test.TestFixture;
import org.junit.jupiter.api.Test;

class TravelEndpointTest {

    final TestFixture testFixture = TestFixture.create(new TravelEndpoint());

    @Test
    void askTravelPlan() {
        AskTravelRequest request = new AskTravelRequest(
                "I have five hours before my train from The Hague Central.",
                "The Hague Central Station",
                5,
                "medium",
                "en",
                "18:00");

        testFixture.whenPost("/api/travel/ask", request)
                .expectResult(TravelPlanResponse.class)
                .<TravelPlanResponse>expectResult(plan -> plan.timeline().size() == 4);
    }
}
