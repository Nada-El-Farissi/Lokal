package com.example.lokal.travel;

import com.example.lokal.travel.api.AskTravelRequest;
import com.example.lokal.travel.api.TravelPlanResponse;
import com.example.lokal.travel.api.TravelPlanResponse.FallbackOption;
import com.example.lokal.travel.api.TravelPlanResponse.PlanAction;
import com.example.lokal.travel.api.TravelPlanResponse.PlanNote;
import com.example.lokal.travel.api.TravelPlanResponse.RecommendedPlace;
import com.example.lokal.travel.api.TravelPlanResponse.TimelineStop;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

final class TravelPlannerService {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

    private TravelPlannerService() {
    }

    static TravelPlanResponse buildPlan(AskTravelRequest request) {
        int hours = request.hoursAvailable() != null ? request.hoursAvailable() : 3;
        String destination = request.destination() != null && !request.destination().isBlank()
                ? request.destination()
                : "The Hague Central Station";
        String beBackBy = request.beBackBy() != null && !request.beBackBy().isBlank()
                ? request.beBackBy()
                : "18:00";

        LocalTime cursor = LocalTime.now().withSecond(0).withNano(0);
        String walkOut = format(cursor);
        cursor = cursor.plusMinutes(12);
        String arrive = format(cursor);
        cursor = cursor.plusMinutes(50);
        String walkBack = format(cursor);
        cursor = cursor.plusMinutes(12);
        String atStation = format(cursor);

        List<TimelineStop> timeline = List.of(
                new TimelineStop(walkOut, "Walk → Binnenhof & Plein", 12,
                        "12 min · 950 m", "Exit station → Stationsweg → Gedempte Gracht → Plein",
                        "€0", "walk"),
                new TimelineStop(arrive, "Binnenhof & Plein", 50,
                        "Courtyard and Ridderzaal — free.", null, "€0", "visit"),
                new TimelineStop(walkBack, "Walk → " + destination, 12,
                        "Same route back.", "Plein → Gedempte Gracht → Stationsweg → station",
                        "€0", "walk"),
                new TimelineStop(atStation, "At the station", 20,
                        "Check departure boards before your train.", null, "€0", "buffer"));

        List<RecommendedPlace> places = List.of(
                new RecommendedPlace("binnenhof", "Binnenhof & Plein",
                        "Parliament courtyard — 12 min walk from the station.", "€0", true),
                new RecommendedPlace("hofvijver", "Hofvijver",
                        "Lake photos beside Binnenhof if you are ahead of schedule.", "€0", false),
                new RecommendedPlace("lunch", "Haagsche Bluf",
                        "Affordable lunch under €15 in a covered courtyard.", "~€12", false));

        return new TravelPlanResponse(
                hours + "-hour layover plan",
                "Walking only · be back by " + beBackBy,
                "Here's a safe " + hours + "-hour plan from " + destination
                        + " — one cultural stop, optional food, all on foot.",
                timeline,
                places,
                List.of(
                        "All on foot — no transport ticket needed.",
                        "Stay near the city centre; skip Scheveningen or Peace Palace before a fixed train.",
                        "Allow 12 min each way to the station.",
                        "Platform numbers can change — recheck boards 10 min before departure."),
                List.of(
                        new PlanNote("Transport", "Walking only — no OV-chip or HTM ticket required."),
                        new PlanNote("Budget", "€0 for sights · lunch ~€12 optional."),
                        new PlanNote("Deadline", "Be at the station by " + beBackBy + "."),
                        new PlanNote("Tickets", "Use action cards below to simulate partner booking.")),
                List.of(
                        new FallbackOption("late", "Running late?",
                                "Skip lunch and head straight back to the station."),
                        new FallbackOption("rain", "Raining?",
                                "Stay under cover at Haagsche Bluf or remain in the station."),
                        new FallbackOption("tired", "Keep it minimal?",
                                "Walk to Binnenhof for photos only, then return.")),
                List.of(
                        new PlanAction("book-transport", "Book HTM day pass", "Simulated partner checkout",
                                "book_transport"),
                        new PlanAction("book-museum", "Reserve Mauritshuis", "Simulated museum ticket",
                                "book_museum")));
    }

    private static String format(LocalTime time) {
        return time.format(TIME);
    }
}
