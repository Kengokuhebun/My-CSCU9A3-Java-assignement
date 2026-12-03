import java.util.List;

public class ScheduleChecker {
    /**
     * Returns true when the candidate clashes with another event in the same venue.
     */
    public boolean hasClash(FestivalEvent candidate, List<FestivalEvent> scheduled) {
        for (FestivalEvent existing : scheduled) {
            if (!existing.getVenue().equals(candidate.getVenue())) continue;
            if (existing.getId().equals(candidate.getId())) continue;

            boolean overlaps = candidate.getStartTime().isBefore(existing.getEndTime())
                    && existing.getStartTime().isBefore(candidate.getEndTime());
            if (overlaps) {
                return true;
            }
        }
        return false;
    }
}