package Graph;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

class GraphGUI extends JPanel {
    private Graph graph;
    private List<Node> nodes;
    private List<Edge> edges;
    private Node selectedNode;

    public GraphGUI(int vertices) {
        this.graph = new Graph(vertices);
        this.nodes = new ArrayList<>();
        this.edges = new ArrayList<>();

        // Create nodes in GUI (spread out horizontally)
        for (int i = 0; i < vertices; i++) {
            nodes.add(new Node(i, 50 + (i * 60), 100));
        }

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                for (Node node : nodes) {
                    if (node.contains(e.getPoint())) {
                        selectedNode = node;
                        return;
                    }
                }
                selectedNode = null;
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (selectedNode != null) {
                    selectedNode.setPosition(e.getX(), e.getY());
                    repaint();
                }
            }
        });
    }

    public void addEdge(int srcIndex, int destIndex, int weight) {
        if (srcIndex >= 0 && srcIndex < nodes.size() && destIndex >= 0 && destIndex < nodes.size()) {
            Node srcNode = nodes.get(srcIndex);
            Node destNode = nodes.get(destIndex);
            edges.add(new Edge(srcNode, destNode, weight));
            repaint();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw edges first so nodes appear on top
        for (Edge edge : edges) {
            edge.draw(g);
        }

        // Draw nodes
        for (Node node : nodes) {
            node.draw(g);
        }
    }

    public void addNode(int x, int y) {
        nodes.add(new Node(nodes.size(), x, y));
        repaint();
    }
}
