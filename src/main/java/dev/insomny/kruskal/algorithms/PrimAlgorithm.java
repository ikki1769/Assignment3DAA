package dev.insomny.kruskal.algorithms;

import java.util.*;

public class PrimAlgorithm {
    private int operationCount;

    public MSTResult findMST(Graph graph) {
        operationCount = 0;
        long startTime = System.nanoTime();

        List<Edge> mst = new ArrayList<>();
        List<String> vertices = graph.getVertices();
        Map<String, List<Edge>> adj = graph.getAdjacencyList();

        if (!graph.isConnected()) {
            throw new IllegalStateException("Graph is disconnected");
        }

        if (vertices.isEmpty()) {
            return new MSTResult(mst, 0, operationCount, 0);
        }

        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        // start from first vertex
        visited.add(vertices.get(0));
        pq.addAll(adj.get(vertices.get(0)));
        operationCount++;

        while (!pq.isEmpty() && visited.size() < vertices.size()) {
            Edge current = pq.poll();
            operationCount++;

            String u = current.getFrom();
            String v = current.getTo();

            // check which vertex is not visited yet
            String next = null;
            if (visited.contains(u) && !visited.contains(v)) {
                next = v;
            } else if (visited.contains(v) && !visited.contains(u)) {
                next = u;
            }

            if (next != null) {
                visited.add(next);
                mst.add(current);
                operationCount++;

                // add edges from newly added vertex
                for (Edge e : adj.get(next)) {
                    if (!visited.contains(e.getTo())) {
                        pq.add(e);
                        operationCount++;
                    }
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