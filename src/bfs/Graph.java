package bfs;
import java.util.*;

public class Graph {
    private int vertices;
    private LinkedList<Integer>[] adj;
    public Graph(int vertices) {
        this.vertices = vertices;
        this.adj=  new LinkedList[vertices];
        for(int i = 0; i< vertices; i++) {
            this.adj[i] = new LinkedList<>();
        }
    }
    public void addEdge(int u, int v) {
        adj[u].add(v);
    }

    public void BFS(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);
        while(!queue.isEmpty()) {
            int cur = queue.poll();
            System.out.print(cur + " ");
            for(int v: adj[cur]) {
                if(!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
    }
}
