package com.algorithms.graph;

import java.util.*;

/**
 * Implementation of Dijkstra's Shortest Path algorithm.
 * 
 * Dijkstra's algorithm finds the shortest path from a source vertex to all
 * other vertices in a weighted graph with non-negative edge weights.
 * 
 * Time Complexity: O(E log V) with priority queue
 * Space Complexity: O(V)
 * 
 * Limitation: Does not work with negative edge weights
 * 
 * Applications:
 * - GPS navigation systems
 * - Network routing protocols
 * - Social network analysis
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class Dijkstra {
    
    /**
     * Represents a vertex with its distance from source.
     */
    private static class Node implements Comparable<Node> {
        int vertex;
        int distance;
        
        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
    
    /**
     * Computes shortest paths from source to all vertices.
     * 
     * @param graph the weighted graph
     * @param source source vertex
     */
    public static void shortestPath(Graph graph, int source) {
        int vertices = graph.getVertices();
        int[] distances = new int[vertices];
        int[] parent = new int[vertices];
        boolean[] visited = new boolean[vertices];
        
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        distances[source] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(source, 0));
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            // Relax all adjacent vertices
            for (Graph.Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                int weight = edge.getWeight();
                
                if (!visited[v] && distances[u] != Integer.MAX_VALUE) {
                    int newDist = distances[u] + weight;
                    
                    if (newDist < distances[v]) {
                        distances[v] = newDist;
                        parent[v] = u;
                        pq.offer(new Node(v, newDist));
                    }
                }
            }
        }
        
        printSolution(distances, parent, source);
    }
    
    /**
     * Finds shortest path between two specific vertices.
     * 
     * @param graph the weighted graph
     * @param source source vertex
     * @param destination destination vertex
     * @return list of vertices in shortest path, or empty if no path exists
     */
    public static List<Integer> findPath(Graph graph, int source, int destination) {
        int vertices = graph.getVertices();
        int[] distances = new int[vertices];
        int[] parent = new int[vertices];
        boolean[] visited = new boolean[vertices];
        
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        distances[source] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(source, 0));
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            if (u == destination) break;
            if (visited[u]) continue;
            visited[u] = true;
            
            for (Graph.Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                int weight = edge.getWeight();
                
                if (!visited[v] && distances[u] != Integer.MAX_VALUE) {
                    int newDist = distances[u] + weight;
                    
                    if (newDist < distances[v]) {
                        distances[v] = newDist;
                        parent[v] = u;
                        pq.offer(new Node(v, newDist));
                    }
                }
            }
        }
        
        return reconstructPath(parent, source, destination);
    }
    
    /**
     * Reconstructs the path from source to destination.
     */
    private static List<Integer> reconstructPath(int[] parent, int source, int dest) {
        List<Integer> path = new ArrayList<>();
        
        if (parent[dest] == -1 && dest != source) {
            return path;  // No path exists
        }
        
        int current = dest;
        while (current != -1) {
            path.add(current);
            if (current == source) break;
            current = parent[current];
        }
        
        Collections.reverse(path);
        return path;
    }
    
    /**
     * Prints the shortest path solution.
     */
    private static void printSolution(int[] distances, int[] parent, int source) {
        System.out.println("Vertex\tDistance\tPath");
        
        for (int i = 0; i < distances.length; i++) {
            System.out.print(i + "\t");
            
            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println("INF\t\tNo path");
            } else {
                System.out.print(distances[i] + "\t\t");
                printPath(parent, source, i);
                System.out.println();
            }
        }
    }
    
    /**
     * Prints the path from source to vertex.
     */
    private static void printPath(int[] parent, int source, int vertex) {
        if (vertex == source) {
            System.out.print(source);
            return;
        }
        
        if (parent[vertex] == -1) {
            return;
        }
        
        printPath(parent, source, parent[vertex]);
        System.out.print(" -> " + vertex);
    }
}
