package Graph;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int vertices = scanner.nextInt();
        System.out.print("Enter number of edges: ");
        int edges = scanner.nextInt();
        
        Graph graph = new Graph(vertices);

        System.out.println("Enter edges (source destination weight):");
        for (int i = 0; i < edges; i++) {
            int src = scanner.nextInt();
            int dest = scanner.nextInt();
            int weight = scanner.nextInt();
            graph.addEdge(src, dest, weight);
        }

        System.out.println("Choose Algorithm: \n1. Kruskal\n2. Dijkstra\n3. Bellman-Ford");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                graph.kruskalMST();
                break;
            case 2:
                System.out.print("Enter start node for Dijkstra: ");
                int startD = scanner.nextInt();
                graph.dijkstra(startD);
                break;
            case 3:
                System.out.print("Enter start node for Bellman-Ford: ");
                int startB = scanner.nextInt();
                graph.bellmanFord(startB);
                break;
            default:
                System.out.println("Invalid choice");
        }
        scanner.close();
    }
}
