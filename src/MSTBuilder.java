import java.util.*;

public class MSTBuilder {
    private Graph graph;
    private int totalWeight;

    public MSTBuilder(Graph g) {
        this.graph = g;
        this.totalWeight = 0;
    }

    public List<Edge> buildMST() {
        List<Edge> result = new ArrayList<>();
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);

        UnionFind uf = new UnionFind(graph.getVertices());

        for (Edge edge : sortedEdges) {
            int root1 = uf.find(edge.u);
            int root2 = uf.find(edge.v);

            if (root1 != root2) {
                result.add(edge);
                uf.union(root1, root2);
                totalWeight += edge.weight;
            }

            if (result.size() == graph.getVertices() - 1) {
                break;
            }
        }

        return result;
    }

    public int getTotalWeight() {
        return totalWeight;
    }
}