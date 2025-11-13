import java.util.*;

public class EdgeReplacer {
    private Graph graph;
    private List<Set<Integer>> components;

    public EdgeReplacer(Graph g, List<Set<Integer>> comp) {
        this.graph = g;
        this.components = comp;
    }

    public Edge findReplacementEdge(List<Edge> mstEdges, Edge removedEdge) {
        if (components.size() != 2) {
            return null;
        }

        Set<Integer> comp1 = components.get(0);
        Set<Integer> comp2 = components.get(1);

        Edge minEdge = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge e : graph.getEdges()) {
            boolean inMST = false;
            for (Edge mstEdge : mstEdges) {
                if (mstEdge.equals(e) && !mstEdge.equals(removedEdge)) {
                    inMST = true;
                    break;
                }
            }

            if (inMST) continue;

            boolean connects = (comp1.contains(e.u) && comp2.contains(e.v)) ||
                    (comp1.contains(e.v) && comp2.contains(e.u));

            if (connects && e.weight < minWeight) {
                minWeight = e.weight;
                minEdge = e;
            }
        }

        return minEdge;
    }
}