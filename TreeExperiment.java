import java.time.LocalDateTime;
import java.util.List;

public class TreeExperiment {
    public static void main(String[] args) {
        List<FestivalEvent> chrono = EventData.chronological();
        FestivalEvent firstEvent = chrono.getFirst();                 // Amber Sky 10:00
        FestivalEvent middleEvent = chrono.get(chrono.size() / 2);    // Harbour 13:30
        FestivalEvent lastEvent = chrono.getLast();                   // Open Water 17:00
        LocalDateTime missingTime = lastEvent.getStartTime().toLocalDate().atTime(17, 15);
        String missingTitle = "Not Scheduled";

        runExperiment("Ordering A - chronological", chrono,
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);
        runExperiment("Ordering B", EventData.orderingB(),
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);
        runExperiment("Ordering C", EventData.orderingC(),
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);

        System.out.println("\n=== Summary Comparison ===");
        printSummaryRow("Ordering A - chronological", buildTree(chrono),
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);
        printSummaryRow("Ordering B", buildTree(EventData.orderingB()),
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);
        printSummaryRow("Ordering C", buildTree(EventData.orderingC()),
                firstEvent, middleEvent, lastEvent, missingTime, missingTitle);

        // Small examples of the supplied operations.
        EventTree demo = buildTree(EventData.orderingC());
        FestivalEvent extra = new Performance("X1", "Late Addition",
                firstEvent.getStartTime().plusMinutes(15),
                30, 80, "Acoustic Stage", "Guest Artist");
        demo.add(extra);
        demo.remove(extra);
    }

    private static EventTree buildTree(List<FestivalEvent> events) {
        EventTree tree = new EventTree();
        for (FestivalEvent event : events) tree.add(event);
        return tree;
    }

    private static void runExperiment(String label, List<FestivalEvent> events,
                                      FestivalEvent firstEvent, FestivalEvent middleEvent,
                                      FestivalEvent lastEvent, LocalDateTime missingTime,
                                      String missingTitle) {
        EventTree tree = buildTree(events);
        System.out.println("\n=== " + label + " ===");
        System.out.println("Size: " + tree.size());
        System.out.println("Height: " + tree.height());
        System.out.println(tree.sideways());

        printSearch("First event (" + firstEvent.getTitle() + ")",
                tree.find(firstEvent.getStartTime(), firstEvent.getTitle()));
        printSearch("Middle event (" + middleEvent.getTitle() + ")",
                tree.find(middleEvent.getStartTime(), middleEvent.getTitle()));
        printSearch("Last event (" + lastEvent.getTitle() + ")",
                tree.find(lastEvent.getStartTime(), lastEvent.getTitle()));
        printSearch("Missing event (" + missingTime.toLocalTime() + " \"" + missingTitle + "\")",
                tree.find(missingTime, missingTitle));
    }

    private static void printSearch(String label, EventTree.SearchResult result) {
        System.out.println("Search [" + label + "] -> found=" +
                (result.event() != null ? result.event().getTitle() : "null") +
                ", nodes visited = " + result.nodesVisited());
    }

    private static void printSummaryRow(String label, EventTree tree,
                                        FestivalEvent firstEvent, FestivalEvent middleEvent,
                                        FestivalEvent lastEvent, LocalDateTime missingTime,
                                        String missingTitle) {
        int vFirst = tree.find(firstEvent.getStartTime(), firstEvent.getTitle()).nodesVisited();
        int vMid = tree.find(middleEvent.getStartTime(), middleEvent.getTitle()).nodesVisited();
        int vLast = tree.find(lastEvent.getStartTime(), lastEvent.getTitle()).nodesVisited();
        int vMiss = tree.find(missingTime, missingTitle).nodesVisited();
        System.out.printf("%-28s | size=%d | height=%d | visits(first=%d, mid=%d, last=%d, miss=%d)%n",
                label, tree.size(), tree.height(), vFirst, vMid, vLast, vMiss);
    }
}