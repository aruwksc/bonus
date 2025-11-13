public class Edge implements Comparable<Edge> {
    int u, v, weight;

    public Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }

    @Override
    public String toString() {
        return "(" + u + " -- " + v + ", weight: " + weight + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge edge = (Edge) obj;
        return (u == edge.u && v == edge.v) || (u == edge.v && v == edge.u);
    }

    public boolean connects(int vertex1, int vertex2) {
        return (u == vertex1 && v == vertex2) || (u == vertex2 && v == vertex1);
    }
}