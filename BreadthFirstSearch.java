/*
Question: Given an undirected graph with n vertices (0 to n - 1) and a list
of edges, print the Breadth-First Search (BFS) traversal starting from a
given source vertex. Visit neighbours in increasing order.

Sample Input:
n = 6
edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 4}, {4, 5}}
source = 0

Sample Output:
0 1 2 3 4 5
*/

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class BreadthFirstSearch {

    static List<Integer> bfs(int n, int[][] edges, int source) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        for (List<Integer> neighbours : graph) {
            Collections.sort(neighbours);
        }

        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[source] = true;
        queue.offer(source);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            for (int neighbour : graph.get(node)) {
                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 6;
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 4}, {4, 5}};
        int source = 0;

        List<Integer> result = bfs(n, edges, source);
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result.get(i));
        }
        System.out.println();
    }
}
