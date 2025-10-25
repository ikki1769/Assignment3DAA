package dev.insomny.kruskal.io;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;

public class JsonWriter {

    public static void writeResults(JsonArray results, String filename) throws IOException {
        JsonObject output = new JsonObject();
        output.add("results", results);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(output);

        Files.write(Paths.get(filename), json.getBytes());
    }
}