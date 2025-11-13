import java.util.*;

public class ComponentFinder {
    private int vertices;
    private List<Edge> mstEdges;
    private Edge removedEdge;

    public ComponentFinder(int v, List<Edge> edges, Edge removed) {
        this.vertices = v;
        this.mstEdges = edges;
        this.removedEdge = removed;
    }

    public List<Set<Integer>> findComponents() {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            adj.put(i, new ArrayList<>());
        }

        for (Edge e : mstEdges) {
            if (!e.equals(removedEdge)) {
                adj.get(e.u).add(e.v);
                adj.get(e.v).add(e.u);
            }
        }
        boolean[] visited = new boolean[vertices];
        List<Set<Integer>> components = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                Set<Integer> component = new HashSet<>();
                dfs(i, adj, visited, component);
                components.add(component);
            }
        }

        return components;
    }

    private void dfs(int v, Map<Integer, List<Integer>> adj, boolean[] visited, Set<Integer> component) {
        visited[v] = true;
        component.add(v);

        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited, component);
            }
        }
    }
}