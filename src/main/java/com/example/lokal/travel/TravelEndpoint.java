package com.example.lokal.travel;

import com.example.lokal.travel.api.AskTravelRequest;
import com.example.lokal.travel.api.TravelPlanResponse;
import io.fluxzero.sdk.tracking.handling.authentication.NoUserRequired;
import io.fluxzero.sdk.web.ApiDoc;
import io.fluxzero.sdk.web.HandlePost;
import io.fluxzero.sdk.web.Path;
import org.springframework.stereotype.Component;

@Component
@Path("/api")
@NoUserRequired
public class TravelEndpoint {

    @HandlePost("/travel/ask")
    @ApiDoc(
            summary = "Ask Lokal for a travel plan",
            operationId = "askTravel",
            description = "Turns a traveller question into a structured journey plan.")
    TravelPlanResponse ask(@ApiDoc(description = "Traveller question and trip context.") AskTravelRequest request) {
        return TravelPlannerService.buildPlan(request);
    }
}
