package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Graph {
    int vertices, edgeCount;
    List<Edge> edges;  // Use a List for dynamic edge storage
    int[][] adjacencyMatrix;
    List<Node> nodes;  // Store nodes

    public Graph(int vertices) {
        this.vertices = vertices;
        this.edgeCount = 0;
        this.edges = new ArrayList<>();
        this.adjacencyMatrix = new int[vertices][vertices];
        this.nodes = new ArrayList<>();

        // Initialize adjacency matrix
        for (int i = 0; i < vertices; i++) {
            Arrays.fill(adjacencyMatrix[i], Integer.MAX_VALUE);
            adjacencyMatrix[i][i] = 0;

            // Create and add nodes (placing them randomly for now)
            nodes.add(new Node(i, 50 + (i * 60), 100));
        }
    }

    public void addEdge(int srcIndex, int destIndex, int weight) {
        if (srcIndex >= 0 && srcIndex < vertices && destIndex >= 0 && destIndex < vertices) {
            Node srcNode = nodes.get(srcIndex);
            Node destNode = nodes.get(destIndex);

            Edge edge = new Edge(srcNode, destNode, weight);
            edges.add(edge);
            adjacencyMatrix[srcIndex][destIndex] = weight;
            adjacencyMatrix[destIndex][srcIndex] = weight; // For an undirected graph
        }
    }

    public void printEdges() {
        for (Edge edge : edges) {
            System.out.println(edge.getSrcNode().getName() + " -> " +
                    edge.getDestNode().getName() + " : " + edge.getWeight());
        }
    }
    public void kruskalMST() {
        // Kruskal's algorithm logic here
    }

    public void dijkstra(int start) {
        // Dijkstra's algorithm logic here
    }

    public void bellmanFord(int start) {
        // Bellman-Ford algorithm logic here
    }
}
