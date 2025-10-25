package dev.insomny.kruskal.models;

import java.util.*;

public class GraphData {
    private int id;
    private String description;
    private List<String> nodes;
    private List<EdgeData> edges;

    public GraphData() {
        this.nodes = new ArrayList<>();
        this.edges = new ArrayList<>();
        this.description = "";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getNodes() {
        return nodes;
    }

    public List<EdgeData> getEdges() {
        return edges;
    }
}