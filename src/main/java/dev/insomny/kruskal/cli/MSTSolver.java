package dev.insomny.kruskal.cli;

import com.google.gson.*;
import dev.insomny.kruskal.algorithms.*;
import dev.insomny.kruskal.io.*;
import dev.insomny.kruskal.models.*;
import java.util.*;
import dev.insomny.kruskal.visualization.GraphVisualizer;

public class MSTSolver {

    public static void main(String[] args) {
        String[] inputFiles = {
                "src/main/resources/small_medium_input.json",
                "src/main/resources/large_input.json",
                "src/main/resources/extralarge_input.json"
        };

        try {
            CsvWriter csvWriter = new CsvWriter("results.csv");

            for (String inputFile : inputFiles) {
                String outputFile = inputFile
                        .replace("src/main/resources/", "")
                        .replace(".json", "_output.json");
                processFile(inputFile, outputFile, csvWriter);
            }

            csvWriter.close();
            System.out.println("\nCSV results saved to: results.csv");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void processFile(String inputFile, String outputFile, CsvWriter csvWriter) {
        try {
            System.out.println("\nReading graphs from: " + inputFile);

            List<GraphData> graphs = JsonReader.readGraphs(inputFile);
            System.out.println("Found " + graphs.size() + " graphs");

            JsonArray results = new JsonArray();

            for (GraphData data : graphs) {
                System.out.println("\n--- Processing Graph #" + data.getId() + " ---");
                JsonObject result = processGraph(data, csvWriter);
                results.add(result);
            }

            JsonWriter.writeResults(results, outputFile);
            System.out.println("Results saved to " + outputFile);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static JsonObject processGraph(GraphData data, CsvWriter csvWriter) {
        JsonObject result = new JsonObject();
        result.addProperty("graph_id", data.getId());

        // build graph
        Graph graph = GraphBuilder.buildGraph(data);

        // input stats
        JsonObject inputStats = new JsonObject();
        inputStats.addProperty("vertices", graph.getVertexCount());
        inputStats.addProperty("edges", graph.getEdgeCount());
        result.add("input_stats", inputStats);

        System.out.println("Vertices: " + graph.getVertexCount() + ", Edges: " + graph.getEdgeCount());

        if (!graph.isConnected()) {
            System.out.println("Graph is disconnected");
            result.addProperty("error", "Graph is disconnected");
            return result;
        }

        try {
            // run Prim
            System.out.println("Running Prim's algorithm...");
            PrimAlgorithm prim = new PrimAlgorithm();
            PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
            result.add("prim", ResultFormatter.formatResult(primResult));

            // run Kruskal
            System.out.println("Running Kruskal's algorithm...");
            KruskalAlgorithm kruskal = new KruskalAlgorithm();
            KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);
            result.add("kruskal", ResultFormatter.formatResult(kruskalResult));

            System.out.println("MST Cost: " + primResult.getTotalCost());
            System.out.println("Prim operations: " + primResult.getOperationCount() +
                    ", time: " + primResult.getExecutionTimeMs() + " ms");
            System.out.println("Kruskal operations: " + kruskalResult.getOperationCount() +
                    ", time: " + kruskalResult.getExecutionTimeMs() + " ms");
            if (graph.getVertexCount() <= 30) {
                try {
                    GraphVisualizer.saveVisualization(
                            graph,
                            primResult.getEdges(),
                            "Prim MST (Graph " + data.getId() + ")",
                            "graph_" + data.getId() + "_prim.png"
                    );

                    GraphVisualizer.saveVisualization(
                            graph,
                            kruskalResult.getEdges(),
                            "Kruskal MST (Graph " + data.getId() + ")",
                            "graph_" + data.getId() + "_kruskal.png"
                    );

                } catch (Exception e) {
                    System.err.println("Error saving visualization for graph " + data.getId() + ": " + e.getMessage());
                }
            }

            // Write to CSV
            csvWriter.writeResult(data.getId(), "Prim",
                    primResult.getExecutionTimeMs(),
                    primResult.getOperationCount(),
                    primResult.getTotalCost());
            csvWriter.writeResult(data.getId(), "Kruskal",
                    kruskalResult.getExecutionTimeMs(),
                    kruskalResult.getOperationCount(),
                    kruskalResult.getTotalCost());

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            result.addProperty("error", e.getMessage());
        }

        return result;
    }
}