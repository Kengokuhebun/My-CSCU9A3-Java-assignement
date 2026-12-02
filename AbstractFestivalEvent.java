import java.time.LocalDateTime;

public abstract class AbstractFestivalEvent implements FestivalEvent {
    protected final String id;
    protected final String title;
    protected final LocalDateTime startTime;
    protected final int durationMinutes;
    protected final int expectedAudience;
    protected final String venue;

    protected AbstractFestivalEvent(String id, String title, LocalDateTime startTime,
                                    int durationMinutes, int expectedAudience, String venue) {
        this.id = id;
        this.title = title;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.expectedAudience = expectedAudience;
        this.venue = venue;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public LocalDateTime getStartTime() {
        return startTime;
    }

    @Override
    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public int getExpectedAudience() {
        return expectedAudience;
    }

    @Override
    public String getVenue() {
        return venue;
    }
}