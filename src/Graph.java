import java.util.*;

public class Graph {
    int vertices;
    List<Edge> edges;

    public Graph(int v) {
        this.vertices = v;
        this.edges = new ArrayList<>();
    }

    public void addEdge(int u, int v, int weight) {
        edges.add(new Edge(u, v, weight));
    }

    public void printGraph() {
        System.out.println("Number of vertices: " + vertices);
        System.out.println("Edges:");
        for (Edge e : edges) {
            System.out.println(e);
        }
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public int getVertices() {
        return vertices;
    }
}