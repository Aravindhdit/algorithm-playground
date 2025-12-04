package com.algorithms.graph;

import java.util.*;

/**
 * Implementation of Depth-First Search (DFS) algorithm.
 * 
 * DFS explores a graph by going as deep as possible along each branch
 * before backtracking.
 * 
 * Time Complexity: O(V + E) where V is vertices and E is edges
 * Space Complexity: O(V) for the visited set and recursion stack
 * 
 * Applications:
 * - Path finding
 * - Cycle detection
 * - Topological sorting
 * - Finding connected components
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class DFS {
    
    /**
     * Performs DFS traversal starting from a given vertex.
     * 
     * @param graph the graph to traverse
     * @param start starting vertex
     */
    public static void traverse(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getVertices()];
        System.out.print("DFS Traversal: ");
        dfsRecursive(graph, start, visited);
        System.out.println();
    }
    
    /**
     * Recursive helper method for DFS.
     * 
     * @param graph the graph
     * @param vertex current vertex
     * @param visited array tracking visited vertices
     */
    private static void dfsRecursive(Graph graph, int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getDestination();
            if (!visited[neighbor]) {
                dfsRecursive(graph, neighbor, visited);
            }
        }
    }
    
    /**
     * Iterative DFS implementation using a stack.
     * 
     * @param graph the graph to traverse
     * @param start starting vertex
     */
    public static void traverseIterative(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getVertices()];
        Stack<Integer> stack = new Stack<>();
        
        stack.push(start);
        System.out.print("DFS Iterative: ");
        
        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            
            if (!visited[vertex]) {
                visited[vertex] = true;
                System.out.print(vertex + " ");
                
                // Push neighbors in reverse order for consistent traversal
                List<Graph.Edge> neighbors = graph.getNeighbors(vertex);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i).getDestination();
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }
    
    /**
     * Checks if a path exists between two vertices.
     * 
     * @param graph the graph
     * @param start starting vertex
     * @param end target vertex
     * @return true if path exists, false otherwise
     */
    public static boolean hasPath(Graph graph, int start, int end) {
        boolean[] visited = new boolean[graph.getVertices()];
        return hasPathHelper(graph, start, end, visited);
    }
    
    private static boolean hasPathHelper(Graph graph, int current, int end, boolean[] visited) {
        if (current == end) {
            return true;
        }
        
        visited[current] = true;
        
        for (Graph.Edge edge : graph.getNeighbors(current)) {
            int neighbor = edge.getDestination();
            if (!visited[neighbor]) {
                if (hasPathHelper(graph, neighbor, end, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }
}
