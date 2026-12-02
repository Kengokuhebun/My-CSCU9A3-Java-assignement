import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Add your own focused tests here (or create additional test classes).
 * The examples below are deliberately incomplete.
 */
public class StudentTests {

    @Test
    void performancePreservesFieldsEndTimeAndStringFormat() {
        LocalDateTime start = LocalDateTime.of(2026, 7, 18, 14, 30);
        Performance perf = new Performance("P1", "Harbour", start, 90, 500, "Main Stage", "Solaris");
        FestivalEvent asEvent = perf;

        assertEquals("P1", asEvent.getId());
        assertEquals("Harbour", asEvent.getTitle());
        assertEquals(start, asEvent.getStartTime());
        assertEquals(90, asEvent.getDurationMinutes());
        assertEquals(start.plusMinutes(90), asEvent.getEndTime());
        assertEquals(500, asEvent.getExpectedAudience());
        assertEquals("Main Stage", asEvent.getVenue());
        assertEquals("Solaris", perf.getArtist());
        assertEquals("14:30 Harbour (performance with Solaris, Main Stage)", perf.toString());
    }

    @Test
    void workshopPreservesFieldsEndTimeAndStringFormat() {
        LocalDateTime start = LocalDateTime.of(2026, 7, 18, 10, 0);
        Workshop workshop = new Workshop("W1", "Sound Design", start, 60, 40, "Studio B", "Maya Lin");
        FestivalEvent asEvent = workshop;

        assertEquals("W1", asEvent.getId());
        assertEquals("Sound Design", asEvent.getTitle());
        assertEquals(start, asEvent.getStartTime());
        assertEquals(60, asEvent.getDurationMinutes());
        assertEquals(start.plusMinutes(60), asEvent.getEndTime());
        assertEquals(40, asEvent.getExpectedAudience());
        assertEquals("Studio B", asEvent.getVenue());
        assertEquals("Maya Lin", workshop.getFacilitator());
        assertEquals("10:00 Sound Design (workshop with Maya Lin, Studio B)", workshop.toString());
    }

    @Test
    void exampleHeightTestToComplete() {
        EventTree tree = new EventTree();
        // TODO Task 2: add events and replace this placeholder with a meaningful assertion.
        assertEquals(0, tree.height());
    }

    @Test
    void sortingTestsToComplete() {
        // TODO Task 5: test normal ordering and ties in start time/audience/title.
        assertTrue(true);
    }
}