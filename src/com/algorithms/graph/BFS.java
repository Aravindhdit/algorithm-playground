package com.algorithms.graph;

import java.util.*;

/**
 * Implementation of Breadth-First Search (BFS) algorithm.
 * 
 * BFS explores a graph level by level, visiting all neighbors of a vertex
 * before moving to the next level.
 * 
 * Time Complexity: O(V + E) where V is vertices and E is edges
 * Space Complexity: O(V) for the queue and visited set
 * 
 * Applications:
 * - Shortest path in unweighted graphs
 * - Level-order traversal
 * - Finding connected components
 * - Testing bipartiteness
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class BFS {
    
    /**
     * Performs BFS traversal starting from a given vertex.
     * 
     * @param graph the graph to traverse
     * @param start starting vertex
     */
    public static void traverse(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getVertices()];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[start] = true;
        queue.offer(start);
        
        System.out.print("BFS Traversal: ");
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getDestination();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }
    
    /**
     * Finds the shortest path from start to end vertex in an unweighted graph.
     * 
     * @param graph the graph
     * @param start starting vertex
     * @param end target vertex
     * @return list of vertices in the shortest path, or empty list if no path exists
     */
    public static List<Integer> shortestPath(Graph graph, int start, int end) {
        boolean[] visited = new boolean[graph.getVertices()];
        int[] parent = new int[graph.getVertices()];
        Arrays.fill(parent, -1);
        
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            
            if (vertex == end) {
                return reconstructPath(parent, start, end);
            }
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getDestination();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = vertex;
                    queue.offer(neighbor);
                }
            }
        }
        
        return new ArrayList<>();  // No path found
    }
    
    /**
     * Reconstructs the path from start to end using parent array.
     * 
     * @param parent parent array from BFS
     * @param start starting vertex
     * @param end ending vertex
     * @return list of vertices in the path
     */
    private static List<Integer> reconstructPath(int[] parent, int start, int end) {
        List<Integer> path = new ArrayList<>();
        int current = end;
        
        while (current != -1) {
            path.add(current);
            if (current == start) break;
            current = parent[current];
        }
        
        Collections.reverse(path);
        return path;
    }
    
    /**
     * Computes the distance from start vertex to all other vertices.
     * 
     * @param graph the graph
     * @param start starting vertex
     * @return array of distances, -1 for unreachable vertices
     */
    public static int[] computeDistances(Graph graph, int start) {
        int[] distances = new int[graph.getVertices()];
        Arrays.fill(distances, -1);
        
        Queue<Integer> queue = new LinkedList<>();
        distances[start] = 0;
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getDestination();
                if (distances[neighbor] == -1) {
                    distances[neighbor] = distances[vertex] + 1;
                    queue.offer(neighbor);
                }
            }
        }
        
        return distances;
    }
}
