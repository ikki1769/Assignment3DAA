package dev.insomny.kruskal.algorithms;

import java.util.*;

public class KruskalAlgorithm {
    private int operationCount;

    public MSTResult findMST(Graph graph) {
        operationCount = 0;
        long startTime = System.nanoTime();

        List<Edge> mst = new ArrayList<>();
        List<String> vertices = graph.getVertices();
        List<Edge> edges = graph.getEdges();

        if (!graph.isConnected()) {
            throw new IllegalStateException("Graph is disconnected");
        }

        if (vertices.isEmpty()) {
            return new MSTResult(mst, 0, operationCount, 0);
        }

        // sort edges by weight
        List<Edge> sortedEdges = new ArrayList<>(edges);
        Collections.sort(sortedEdges);
        operationCount += edges.size();

        UnionFind uf = new UnionFind(vertices);

        for (Edge edge : sortedEdges) {
            operationCount++;

            String u = edge.getFrom();
            String v = edge.getTo();

            // check if adding this edge creates cycle
            if (uf.find(u) != uf.find(v)) {
                mst.add(edge);
                uf.union(u, v);
                operationCount++;

                if (mst.size() == vertices.size() - 1) {
                    break;
                }
            }
        }
        long endTime = System.nanoTime();
        double time = (endTime - startTime) / 1_000_000.0;

        int cost = 0;
        for (Edge e : mst) {
            cost += e.getWeight();
        }

        return new MSTResult(mst, cost, operationCount, time);
    }

    // Union-Find data structure for cycle detection
    private class UnionFind {
        private Map<String, String> parent;
        private Map<String, Integer> rank;

        public UnionFind(List<String> vertices) {
            parent = new HashMap<>();
            rank = new HashMap<>();
            for (String v : vertices) {
                parent.put(v, v);
                rank.put(v, 0);
            }
        }

        public String find(String x) {
            if (!parent.get(x).equals(x)) {
                parent.put(x, find(parent.get(x)));
                operationCount++;
            }
            return parent.get(x);
        }

        public void union(String x, String y) {
            String rootX = find(x);
            String rootY = find(y);

            if (rootX.equals(rootY)) return;

            if (rank.get(rootX) < rank.get(rootY)) {
                parent.put(rootX, rootY);
            } else if (rank.get(rootX) > rank.get(rootY)) {
                parent.put(rootY, rootX);
            } else {
                parent.put(rootY, rootX);
                rank.put(rootX, rank.get(rootX) + 1);
            }
            operationCount++;
        }
    }

    public static class MSTResult {
        private List<Edge> edges;
        private int totalCost;
        private int operationCount;
        private double executionTimeMs;

        public MSTResult(List<Edge> edges, int totalCost, int operationCount, double executionTimeMs) {
            this.edges = edges;
            this.totalCost = totalCost;
            this.operationCount = operationCount;
            this.executionTimeMs = executionTimeMs;
        }

        public List<Edge> getEdges() {
            return edges;
        }

        public int getTotalCost() {
            return totalCost;
        }

        public int getOperationCount() {
            return operationCount;
        }

        public double getExecutionTimeMs() {
            return executionTimeMs;
        }
    }
}