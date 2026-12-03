public class GraphExperiment {
    public static void main(String[] args) {
        investigate("Graph A", GraphData.graphA(), "Entrance", "Acoustic Stage", true);
        investigate("Graph B", GraphData.graphB(), "Entrance", "Acoustic Stage", true);
        investigate("Graph B", GraphData.graphB(), "Entrance", "Workshop", true);

        // Replace this with your student ID number specified in the assessment instructions.
        long seed = 3520872;
        SiteGraph generated = GraphData.generatedGraph(seed);
        investigate("Generated graph (seed " + seed + ")", generated, "L0", "L17", true);
    }

    private static void investigate(String name, SiteGraph graph,
                                    String start, String goal, boolean visualise) {
        SiteGraph.SearchStats bfsStats = graph.breadthFirstSearchStats(start, goal);
        SiteGraph.SearchStats dfsStats = graph.depthFirstSearchStats(start, goal);
        String label = name + ": " + start + " -> " + goal;

        System.out.printf("%n%s%n", label);
        print("BFS", bfsStats.result(), bfsStats.maxFrontierSize());
        print("DFS", dfsStats.result(), dfsStats.maxFrontierSize());

        if (visualise) {
            GraphVisualiser.show(graph, bfsStats.result(), label + " - BFS");
            GraphVisualiser.show(graph, dfsStats.result(), label + " - DFS");
        }
    }

    private static void print(String algorithm, SearchResult result, int maxFrontierSize) {
        System.out.printf("%-4s route=%s, edges=%d, vertices visited=%d, max frontier=%d%n",
                algorithm, result.route(), result.routeLengthInEdges(),
                result.verticesVisited(), maxFrontierSize);
    }
}