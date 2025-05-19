package dfs;
import java.util.*;
public class Graph {
    private int vertices;
    private LinkedList<Integer>[] adj;
    public Graph(int vertices) {
        this.vertices = vertices;
        this.adj = new LinkedList[vertices];
        for(int i = 0; i< vertices; i++) {
            this.adj[i] = new LinkedList<>();
        }
    }
    public void addEdge(int u, int v)  {
        adj[u].add(v);
    }
    public void DFS(int u) {
        boolean [] visited = new boolean[vertices];
        rec(u, visited);
    }
    private void rec(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");;
        for(int v: adj[u]) {
            if(!visited[v]){
                rec(v, visited);
            }
        }
    }
}
