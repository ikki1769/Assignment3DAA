package dev.insomny.kruskal.io;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

public class CsvWriter {

    private FileWriter writer;

    public CsvWriter(String filename) throws IOException {
        writer = new FileWriter(filename);
        writeHeader();
    }

    private void writeHeader() throws IOException {
        writer.append("graph_id,algorithm,execution_time_ms,operation_count,total_cost\n");
    }

    public void writeResult(int graphId, String algorithm, double executionTime,
                            int operationCount, int totalCost) throws IOException {
        writer.append(String.format(Locale.US, "%d,%s,%.3f,%d,%d\n",
                graphId, algorithm, executionTime, operationCount, totalCost));
    }

    public void close() throws IOException {
        if (writer != null) {
            writer.flush();
            writer.close();
        }
    }
}