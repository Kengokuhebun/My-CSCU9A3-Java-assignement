import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Focused JUnit 5 tests for the festival scheduling assignment.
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
    void treeHeightAndFindNodeVisitsBehaveAsExpected() {
        EventTree tree = new EventTree();
        assertEquals(0, tree.height());
        EventTree.SearchResult emptyMiss = tree.find(LocalDateTime.of(2026, 7, 18, 12, 0), "Missing");
        assertNull(emptyMiss.event());
        assertEquals(0, emptyMiss.nodesVisited());

        LocalDateTime t10 = LocalDateTime.of(2026, 7, 18, 10, 0);
        LocalDateTime t09 = LocalDateTime.of(2026, 7, 18, 9, 0);
        LocalDateTime t11 = LocalDateTime.of(2026, 7, 18, 11, 0);

        FestivalEvent rootEv = new Performance("E1", "Mid", t10, 60, 100, "Stage 1", "A");
        FestivalEvent leftEv = new Workshop("E2", "Early", t09, 60, 50, "Room 1", "B");
        FestivalEvent rightEv = new Performance("E3", "Late", t11, 60, 120, "Stage 2", "C");

        tree.add(rootEv);
        assertEquals(1, tree.height());

        tree.add(leftEv);
        tree.add(rightEv);
        assertEquals(2, tree.height());

        EventTree.SearchResult foundRoot = tree.find(t10, "Mid");
        assertEquals(rootEv, foundRoot.event());
        assertEquals(1, foundRoot.nodesVisited());

        EventTree.SearchResult foundRight = tree.find(t11, "Late");
        assertEquals(rightEv, foundRight.event());
        assertEquals(2, foundRight.nodesVisited());

        EventTree.SearchResult miss = tree.find(LocalDateTime.of(2026, 7, 18, 15, 0), "Nope");
        assertNull(miss.event());
        assertEquals(2, miss.nodesVisited());
    }

    @Test
    void scheduleCheckerHandlesSpanningAndBackToBackEvents() {
        ScheduleChecker checker = new ScheduleChecker();
        LocalDateTime base = LocalDateTime.of(2026, 7, 18, 12, 0);

        FestivalEvent existing = new Performance("E1", "Mid Set", base.plusMinutes(30), 30, 200, "Main Stage", "Act A");
        FestivalEvent spanningCandidate = new Performance("E2", "Long Set", base, 120, 300, "Main Stage", "Act B");
        FestivalEvent backToBackBefore = new Workshop("E3", "Early Talk", base, 30, 50, "Main Stage", "Host C");
        FestivalEvent backToBackAfter = new Workshop("E4", "Late Talk", base.plusHours(1), 30, 50, "Main Stage", "Host D");

        assertTrue(checker.hasClash(spanningCandidate, List.of(existing)));
        assertFalse(checker.hasClash(backToBackBefore, List.of(existing)));
        assertFalse(checker.hasClash(backToBackAfter, List.of(existing)));
        assertFalse(checker.hasClash(existing, List.of(existing)));
    }

    @Test
    void bfsFindsShortestEdgePathAndDfsFindsValidPath() {
        SiteGraph graph = new SiteGraph();
        graph.addPath("Start", "A");
        graph.addPath("A", "Goal");
        graph.addPath("Start", "B");
        graph.addPath("B", "C");
        graph.addPath("C", "Goal");

        SearchResult bfs = graph.breadthFirstSearch("Start", "Goal");
        SearchResult dfs = graph.depthFirstSearch("Start", "Goal");

        assertTrue(bfs.found());
        assertEquals(2, bfs.routeLengthInEdges());
        assertEquals("Start", bfs.route().getFirst());
        assertEquals("Goal", bfs.route().getLast());

        assertTrue(dfs.found());
        assertEquals("Start", dfs.route().getFirst());
        assertEquals("Goal", dfs.route().getLast());
    }

    @Test
    void disconnectedLocationsReturnNotFoundAndInvalidLocationThrows() {
        SiteGraph graph = new SiteGraph();
        graph.addPath("A", "B");
        graph.addLocation("Isolated");

        SearchResult bfs = graph.breadthFirstSearch("A", "Isolated");
        SearchResult dfs = graph.depthFirstSearch("A", "Isolated");

        assertFalse(bfs.found());
        assertEquals(-1, bfs.routeLengthInEdges());
        assertFalse(dfs.found());
        assertEquals(-1, dfs.routeLengthInEdges());

        assertThrows(IllegalArgumentException.class,
                () -> graph.breadthFirstSearch("Unknown", "A"));
    }

    @Test
    void quickSortOrdersByStartTimeAudienceDescThenTitleIgnoreCase() {
        LocalDateTime t12 = LocalDateTime.of(2026, 7, 18, 12, 0);
        LocalDateTime t10 = LocalDateTime.of(2026, 7, 18, 10, 0);

        FestivalEvent later = new Performance("1", "Later Act", t12, 60, 900, "Main", "A");
        FestivalEvent tieAudienceZ = new Workshop("2", "zebra workshop", t10, 45, 200, "Room 1", "B");
        FestivalEvent tieAudienceA = new Performance("3", "Alpha Set", t10, 60, 200, "Stage 2", "C");
        FestivalEvent highestAudience = new Performance("4", "Headliner", t10, 90, 500, "Main", "D");

        List<FestivalEvent> events = new ArrayList<>(List.of(later, tieAudienceZ, tieAudienceA, highestAudience));
        FestivalSorter.quickSort(events);

        assertEquals(List.of(highestAudience, tieAudienceA, tieAudienceZ, later), events);
    }
}