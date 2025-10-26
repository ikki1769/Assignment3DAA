
import dev.insomny.kruskal.algorithms.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class MSTTest {

    @Test
    public void testSimpleGraph() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("A", "C", 3);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertEquals(primResult.getTotalCost(), kruskalResult.getTotalCost());
        assertEquals(3, primResult.getTotalCost());
        assertEquals(2, primResult.getEdges().size());
        assertEquals(2, kruskalResult.getEdges().size());
    }

    @Test
    public void testCostsMatch() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 3);
        graph.addEdge("B", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 7);
        graph.addEdge("D", "E", 6);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertEquals(primResult.getTotalCost(), kruskalResult.getTotalCost());
    }

    @Test
    public void testEdgeCountIsVMinusOne() {
        Graph graph = new Graph();
        graph.addEdge("V1", "V2", 5);
        graph.addEdge("V2", "V3", 3);
        graph.addEdge("V3", "V4", 7);
        graph.addEdge("V1", "V4", 10);
        graph.addEdge("V2", "V4", 8);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        int expectedEdges = graph.getVertexCount() - 1;

        assertEquals(expectedEdges, primResult.getEdges().size());
        assertEquals(expectedEdges, kruskalResult.getEdges().size());
    }

    @Test
    public void testMSTIsAcyclic() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "D", 3);
        graph.addEdge("D", "A", 4);
        graph.addEdge("A", "C", 5);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertTrue(checkAcyclic(primResult.getEdges(), graph.getVertexCount()));
        assertTrue(checkAcyclic(kruskalResult.getEdges(), graph.getVertexCount()));
    }

    @Test
    public void testConnectsAllVertices() {
        Graph graph = new Graph();
        graph.addEdge("X", "Y", 5);
        graph.addEdge("Y", "Z", 3);
        graph.addEdge("Z", "W", 7);
        graph.addEdge("X", "W", 10);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        Set<String> vertices = new HashSet<>(graph.getVertices());

        assertTrue(checkConnectivity(primResult.getEdges(), vertices));
        assertTrue(checkConnectivity(kruskalResult.getEdges(), vertices));
    }

    @Test
    public void testExecutionTimeIsValid() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "D", 3);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertTrue(primResult.getExecutionTimeMs() >= 0);
        assertTrue(kruskalResult.getExecutionTimeMs() >= 0);
    }

    @Test
    public void testOperationCountIsPositive() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertTrue(primResult.getOperationCount() > 0);
        assertTrue(kruskalResult.getOperationCount() > 0);
    }

    @Test
    public void testEmptyGraph() {
        Graph graph = new Graph();

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertEquals(0, primResult.getTotalCost());
        assertEquals(0, kruskalResult.getTotalCost());
        assertEquals(0, primResult.getEdges().size());
        assertEquals(0, kruskalResult.getEdges().size());
    }

    @Test
    public void testDisconnectedGraph() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("C", "D", 2);

        assertFalse(graph.isConnected());

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        assertThrows(IllegalStateException.class, () -> prim.findMST(graph));
        assertThrows(IllegalStateException.class, () -> kruskal.findMST(graph));
    }

    @Test
    public void testLargerGraph() {
        Graph graph = new Graph();

        for (int i = 0; i < 10; i++) {
            for (int j = i + 1; j < 10; j++) {
                graph.addEdge("V" + i, "V" + j, (i + j) % 10 + 1);
            }
        }

        PrimAlgorithm prim = new PrimAlgorithm();
        KruskalAlgorithm kruskal = new KruskalAlgorithm();

        PrimAlgorithm.MSTResult primResult = prim.findMST(graph);
        KruskalAlgorithm.MSTResult kruskalResult = kruskal.findMST(graph);

        assertEquals(primResult.getTotalCost(), kruskalResult.getTotalCost());
        assertEquals(9, primResult.getEdges().size());
    }

    private boolean checkAcyclic(List<Edge> edges, int vertexCount) {
        if (edges.size() != vertexCount - 1) return false;

        Map<String, List<String>> adj = new HashMap<>();
        for (Edge e : edges) {
            adj.putIfAbsent(e.getFrom(), new ArrayList<>());
            adj.putIfAbsent(e.getTo(), new ArrayList<>());
            adj.get(e.getFrom()).add(e.getTo());
            adj.get(e.getTo()).add(e.getFrom());
        }

        if (edges.isEmpty()) return true;

        Set<String> visited = new HashSet<>();
        String start = edges.get(0).getFrom();
        return !hasCycle(start, null, adj, visited);
    }

    private boolean hasCycle(String node, String parent, Map<String, List<String>> adj, Set<String> visited) {
        visited.add(node);

        for (String neighbor : adj.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                if (hasCycle(neighbor, node, adj, visited)) return true;
            } else if (parent == null || !neighbor.equals(parent)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkConnectivity(List<Edge> edges, Set<String> allVertices) {
        if (edges.isEmpty()) return allVertices.size() <= 1;

        Set<String> connected = new HashSet<>();
        for (Edge e : edges) {
            connected.add(e.getFrom());
            connected.add(e.getTo());
        }

        return connected.equals(allVertices);
    }
}