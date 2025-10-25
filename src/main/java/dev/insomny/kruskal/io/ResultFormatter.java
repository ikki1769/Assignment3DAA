package dev.insomny.kruskal.io;

import com.google.gson.*;
import dev.insomny.kruskal.algorithms.*;
import java.util.List;

public class ResultFormatter {

    public static JsonObject formatResult(Object result) {
        JsonObject json = new JsonObject();

        List<Edge> edges;
        int totalCost;
        int ops;
        double time;

        if (result instanceof PrimAlgorithm.MSTResult) {
            PrimAlgorithm.MSTResult r = (PrimAlgorithm.MSTResult) result;
            edges = r.getEdges();
            totalCost = r.getTotalCost();
            ops = r.getOperationCount();
            time = r.getExecutionTimeMs();
        } else {
            KruskalAlgorithm.MSTResult r = (KruskalAlgorithm.MSTResult) result;
            edges = r.getEdges();
            totalCost = r.getTotalCost();
            ops = r.getOperationCount();
            time = r.getExecutionTimeMs();
        }

        JsonArray mstEdges = new JsonArray();
        for (Edge edge : edges) {
            JsonObject e = new JsonObject();
            e.addProperty("from", edge.getFrom());
            e.addProperty("to", edge.getTo());
            e.addProperty("weight", edge.getWeight());
            mstEdges.add(e);
        }

        json.add("mst_edges", mstEdges);
        json.addProperty("total_cost", totalCost);
        json.addProperty("operations_count", ops);
        json.addProperty("execution_time_ms", time);

        return json;
    }
}