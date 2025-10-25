package dev.insomny.kruskal.io;

import com.google.gson.*;
import dev.insomny.kruskal.models.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class JsonReader {

    public static List<GraphData> readGraphs(String filename) throws IOException {
        List<GraphData> graphs = new ArrayList<>();

        String content = new String(Files.readAllBytes(Paths.get(filename)));
        JsonObject json = JsonParser.parseString(content).getAsJsonObject();
        JsonArray graphsArray = json.getAsJsonArray("graphs");

        for (JsonElement elem : graphsArray) {
            JsonObject graphJson = elem.getAsJsonObject();
            GraphData data = new GraphData();

            data.setId(graphJson.get("id").getAsInt());

            if (graphJson.has("description")) {
                data.setDescription(graphJson.get("description").getAsString());
            }

            // read nodes
            JsonArray nodes = graphJson.getAsJsonArray("nodes");
            for (JsonElement node : nodes) {
                data.getNodes().add(node.getAsString());
            }

            // read edges
            JsonArray edges = graphJson.getAsJsonArray("edges");
            for (JsonElement edge : edges) {
                JsonObject e = edge.getAsJsonObject();
                String from = e.get("from").getAsString();
                String to = e.get("to").getAsString();
                int weight = e.get("weight").getAsInt();
                data.getEdges().add(new EdgeData(from, to, weight));
            }

            graphs.add(data);
        }

        return graphs;
    }
}