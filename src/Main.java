import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(6);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(3, 4, 2);
        graph.addEdge(4, 5, 6);

        System.out.println("Original Graph:");
        graph.printGraph();
        System.out.println();

        // Build MST
        MSTBuilder mstBuilder = new MSTBuilder(graph);
        List<Edge> mstEdges = mstBuilder.buildMST();

        System.out.println("MST Edges before removal:");
        for (Edge e : mstEdges) {
            System.out.println(e);
        }
        System.out.println("Total MST weight: " + mstBuilder.getTotalWeight());
        System.out.println();

        if (!mstEdges.isEmpty()) {
            Edge removedEdge = mstEdges.get(mstEdges.size() / 2);
            System.out.println("Removing edge: " + removedEdge);
            System.out.println();

            ComponentFinder cf = new ComponentFinder(graph.vertices, mstEdges, removedEdge);
            List<Set<Integer>> components = cf.findComponents();

            System.out.println("Components after edge removal:");
            for (int i = 0; i < components.size(); i++) {
                System.out.println("Component " + (i + 1) + ": " + components.get(i));
            }
            System.out.println();

            EdgeReplacer replacer = new EdgeReplacer(graph, components);
            Edge replacement = replacer.findReplacementEdge(mstEdges, removedEdge);

            if (replacement != null) {
                System.out.println("Found replacement edge: " + replacement);
                System.out.println();

                List<Edge> newMST = new ArrayList<>();
                for (Edge e : mstEdges) {
                    if (!e.equals(removedEdge)) {
                        newMST.add(e);
                    }
                }
                newMST.add(replacement);

                System.out.println("New MST Edges:");
                int totalWeight = 0;
                for (Edge e : newMST) {
                    System.out.println(e);
                    totalWeight += e.weight;
                }
                System.out.println("Total new MST weight: " + totalWeight);
            } else {
                System.out.println("No replacement edge found!");
            }
        }
    }
}