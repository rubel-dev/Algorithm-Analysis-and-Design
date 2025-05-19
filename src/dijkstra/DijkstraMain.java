package dijkstra;
import java.util.*;

public class DijkstraMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        int[][] graph = new int[V][V];

        System.out.println("Enter adjacency matrix (use 0 if there is no edge):");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter source vertex (0 to " + (V - 1) + "): ");
        int source = sc.nextInt();

        ShortestPath sp = new ShortestPath();
        sp.dijkstra(graph, source);
    }
}
