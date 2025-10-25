package dev.insomny.kruskal.io;

import dev.insomny.kruskal.algorithms.Graph;
import dev.insomny.kruskal.models.*;

public class GraphBuilder {

    public static Graph buildGraph(GraphData data) {
        Graph graph = new Graph();

        for (EdgeData edge : data.getEdges()) {
            graph.addEdge(edge.getFrom(), edge.getTo(), edge.getWeight());
        }

        return graph;
    }
}