package dev.insomny.kruskal.visualization;

import dev.insomny.kruskal.algorithms.Edge;
import dev.insomny.kruskal.algorithms.Graph;
import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;

public class GraphVisualizer extends JPanel {
    private Graph graph;
    private List<Edge> mstEdges;
    private Map<String, Point> positions;
    private String title;

    public GraphVisualizer(Graph graph, List<Edge> mstEdges, String title) {
        this.graph = graph;
        this.mstEdges = mstEdges;
        this.title = title;
        this.positions = new HashMap<>();

        // arrange vertices in a circular layout
        List<String> vertices = graph.getVertices();
        int n = vertices.size();
        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n - Math.PI / 2;
            int x = 400 + (int)(220 * Math.cos(angle));
            int y = 300 + (int)(220 * Math.sin(angle));
            positions.put(vertices.get(i), new Point(x, y));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // white background
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, 800, 650);

        // title
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(title, 20, 30);

        // draw all edges with weights
        for (Edge edge : graph.getEdges()) {
            Point p1 = positions.get(edge.getFrom());
            Point p2 = positions.get(edge.getTo());
            if (p1 == null || p2 == null) continue;

            // check if the edge is part of the MST
            boolean inMST = false;
            for (Edge mst : mstEdges) {
                if ((mst.getFrom().equals(edge.getFrom()) && mst.getTo().equals(edge.getTo())) ||
                        (mst.getFrom().equals(edge.getTo()) && mst.getTo().equals(edge.getFrom()))) {
                    inMST = true;
                    break;
                }
            }

            // draw the edge
            if (inMST) {
                g2.setColor(Color.RED);
                g2.setStroke(new BasicStroke(3));
            } else {
                g2.setColor(Color.LIGHT_GRAY);
                g2.setStroke(new BasicStroke(1));
            }
            g2.drawLine(p1.x, p1.y, p2.x, p2.y);

            // draw edge weight
            int mx = (p1.x + p2.x) / 2;
            int my = (p1.y + p2.y) / 2;

            // white background under the weight label
            g2.setColor(Color.WHITE);
            g2.fillRect(mx - 12, my - 10, 24, 16);

            // edge weight text
            g2.setColor(inMST ? Color.RED : Color.GRAY);
            g2.setFont(new Font("Arial", Font.BOLD, 11));
            String w = String.valueOf(edge.getWeight());
            g2.drawString(w, mx - 6, my + 3);
        }

        // draw vertices
        for (String v : positions.keySet()) {
            Point p = positions.get(v);

            // draw vertex circle
            g2.setColor(Color.WHITE);
            g2.fillOval(p.x - 18, p.y - 18, 36, 36);
            g2.setColor(Color.BLUE);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(p.x - 18, p.y - 18, 36, 36);

            // draw vertex label
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.drawString(v, p.x - 5, p.y + 4);
        }

        // draw legend
        g2.setFont(new Font("Arial", Font.PLAIN, 11));
        g2.setColor(Color.LIGHT_GRAY);
        g2.setStroke(new BasicStroke(1));
        g2.drawLine(20, 600, 50, 600);
        g2.setColor(Color.BLACK);
        g2.drawString("All edges", 55, 603);

        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(130, 600, 160, 600);
        g2.setColor(Color.BLACK);
        g2.drawString("MST", 165, 603);
    }

    public static void saveVisualization(Graph graph, List<Edge> mstEdges, String title, String filename) {
        try {
            GraphVisualizer panel = new GraphVisualizer(graph, mstEdges, title);
            BufferedImage img = new BufferedImage(800, 650, BufferedImage.TYPE_INT_RGB);
            panel.setSize(800, 650);
            panel.paintComponent(img.getGraphics());
            ImageIO.write(img, "PNG", new File(filename));
            System.out.println("  Saved: " + filename);
        } catch (Exception e) {
            System.err.println("  Error: " + e.getMessage());
        }
    }
}
