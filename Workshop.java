import java.time.LocalDateTime;

public class Workshop extends AbstractFestivalEvent {
    private final String facilitator;

    public Workshop(String id, String title, LocalDateTime startTime,
                    int durationMinutes, int expectedAudience,
                    String venue, String facilitator) {
        super(id, title, startTime, durationMinutes, expectedAudience, venue);
        this.facilitator = facilitator;
    }

    public String getFacilitator() {
        return facilitator;
    }

    @Override
    public String toString() {
        return startTime.toLocalTime() + " " + title + " (workshop with " + facilitator + ", " + venue + ")";
    }
}