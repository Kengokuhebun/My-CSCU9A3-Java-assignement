import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortExperiment {
    public static void main(String[] args) {
        runCase("EventData.chronological()", new ArrayList<>(EventData.chronological()));

        List<FestivalEvent> reversed = new ArrayList<>(EventData.chronological());
        Collections.reverse(reversed);
        runCase("EventData.chronological() reversed", reversed);

        runCase("EventData.orderingC()", new ArrayList<>(EventData.orderingC()));

        runCase("EventData.generated(200) sorted", new ArrayList<>(EventData.generated(200)));
        runCase("EventData.generated(200) shuffled", new ArrayList<>(EventData.generatedShuffled(200)));

        runCase("EventData.generated(1000) sorted", new ArrayList<>(EventData.generated(1000)));
        runCase("EventData.generated(1000) shuffled", new ArrayList<>(EventData.generatedShuffled(1000)));

        System.out.println("\n--- Identical 'Silent Disco' Events ---");
        for (int n : new int[]{10, 50, 100, 200, 500, 1000}) {
            List<FestivalEvent> identical = new ArrayList<>();
            LocalDateTime time = LocalDateTime.of(2026, 7, 18, 22, 0);
            for (int i = 0; i < n; i++) {
                identical.add(new Performance("SD" + i, "Silent Disco", time, 60, 300, "Stage " + i, "DJ"));
            }
            runCase("Identical Silent Disco (n=" + n + ")", identical);
        }
    }

    private static void runCase(String label, List<FestivalEvent> list) {
        FestivalSorter.quickSort(list);
        System.out.printf("%-38s | n=%-4d | comparisons=%d%n",
                label, list.size(), FestivalSorter.getComparisonCount());
    }
}
