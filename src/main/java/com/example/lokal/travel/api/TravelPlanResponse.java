package com.example.lokal.travel.api;

import java.util.List;

public record TravelPlanResponse(
        String title,
        String subtitle,
        String reply,
        List<TimelineStop> timeline,
        List<RecommendedPlace> places,
        List<String> routeTips,
        List<PlanNote> practicalNotes,
        List<FallbackOption> fallbacks,
        List<PlanAction> actions) {

    public record TimelineStop(
            String time,
            String title,
            int durationMinutes,
            String description,
            String how,
            String cost,
            String kind) {
    }

    public record RecommendedPlace(
            String id,
            String name,
            String description,
            String cost,
            boolean primary) {
    }

    public record PlanNote(String title, String body) {
    }

    public record FallbackOption(String id, String label, String description) {
    }

    public record PlanAction(String id, String label, String description, String actionType) {
    }
}
