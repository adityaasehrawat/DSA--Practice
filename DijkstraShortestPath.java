/*
Question: Given a weighted undirected graph with non-negative edge weights,
find the shortest distance from a source node to every other node using
Dijkstra's algorithm. Print -1 for a node that cannot be reached.

Sample Input:
nodes = 5, source = 0
edges = {{0, 1, 2}, {0, 2, 4}, {1, 2, 1}, {1, 3, 7},
         {2, 3, 2}, {3, 4, 1}, {2, 4, 5}}

Sample Output:
0 2 3 5 6
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class DijkstraShortestPath {

    static int[] dijkstra(int nodes, int[][] edges, int source) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < nodes; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], weight = edge[2];
            graph.get(u).add(new int[] {v, weight});
            graph.get(v).add(new int[] {u, weight});
        }

        int[] distance = new int[nodes];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        // Each entry is {distance from source, node}.
        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[] {0, source});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int dist = current[0], node = current[1];
            if (dist > distance[node]) {
                continue; // A shorter path to this node is already known.
            }
            for (int[] neighbour : graph.get(node)) {
                int next = neighbour[0];
                int newDist = dist + neighbour[1];
                if (newDist < distance[next]) {
                    distance[next] = newDist;
                    pq.offer(new int[] {newDist, next});
                }
            }
        }

        for (int i = 0; i < nodes; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                distance[i] = -1;
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        int nodes = 5;
        int source = 0;
        int[][] edges = {
            {0, 1, 2}, {0, 2, 4}, {1, 2, 1}, {1, 3, 7},
            {2, 3, 2}, {3, 4, 1}, {2, 4, 5}
        };

        int[] result = dijkstra(nodes, edges, source);
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
