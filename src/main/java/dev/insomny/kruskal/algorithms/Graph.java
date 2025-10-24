package dev.insomny.kruskal.algorithms;

import java.util.*;

public class Graph {
    private List<String> vertices;
    private List<Edge> edges;
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();
        this.adjacencyList = new HashMap<>();
    }

    public void addEdge(String from, String to, int weight) {
        // add vertices if not exist
        if (!vertices.contains(from)) {
            vertices.add(from);
            adjacencyList.put(from, new ArrayList<>());
        }
        if (!vertices.contains(to)) {
            vertices.add(to);
            adjacencyList.put(to, new ArrayList<>());
        }

        // add edge
        Edge edge = new Edge(from, to, weight);
        edges.add(edge);

        // add to adjacency list (both directions for undirected graph)
        adjacencyList.get(from).add(edge);
        adjacencyList.get(to).add(new Edge(to, from, weight));
    }

    public List<String> getVertices() {
        return vertices;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public Map<String, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edges.size();
    }

    // check if graph is connected  "Disconnected graphs are handled gracefully (no MST or clear indication)"
    public boolean isConnected() {
        if (vertices.isEmpty()) return true;

        Set<String> visited = new HashSet<>();
        dfs(vertices.get(0), visited);

        return visited.size() == vertices.size();
    }

    private void dfs(String vertex, Set<String> visited) {
        visited.add(vertex);
        for (Edge edge : adjacencyList.get(vertex)) {
            String neighbor = edge.getTo();
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    @Override
    public String toString() {
        return "Graph: " + vertices.size() + " vertices, " + edges.size() + " edges";
    }
}