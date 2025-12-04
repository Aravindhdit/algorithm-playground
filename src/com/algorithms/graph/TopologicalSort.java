package com.algorithms.graph;

import java.util.*;

/**
 * Implementation of Topological Sort algorithm.
 * 
 * Topological sorting produces a linear ordering of vertices such that
 * for every directed edge (u, v), vertex u comes before v in the ordering.
 * 
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 * 
 * Only works on Directed Acyclic Graphs (DAGs).
 * 
 * Applications:
 * - Task scheduling with dependencies
 * - Build systems (make, maven)
 * - Course prerequisite ordering
 * - Resolving symbol dependencies in linkers
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class TopologicalSort {
    
    /**
     * Performs topological sort on a directed acyclic graph.
     * Uses DFS-based approach.
     * 
     * @param graph the directed graph
     * @return list of vertices in topological order, or empty if cycle detected
     */
    public static List<Integer> sort(Graph graph) {
        int vertices = graph.getVertices();
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();
        
        // Call DFS for all unvisited vertices
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (!dfs(graph, i, visited, stack, new boolean[vertices])) {
                    return new ArrayList<>();  // Cycle detected
                }
            }
        }
        
        // Pop all vertices from stack to get topological order
        List<Integer> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        
        return result;
    }
    
    /**
     * DFS helper for topological sort with cycle detection.
     * 
     * @param graph the graph
     * @param vertex current vertex
     * @param visited visited array
     * @param stack stack to store result
     * @param recStack recursion stack for cycle detection
     * @return false if cycle detected, true otherwise
     */
    private static boolean dfs(Graph graph, int vertex, boolean[] visited, 
                               Stack<Integer> stack, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true;
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getDestination();
            
            if (recStack[neighbor]) {
                return false;  // Cycle detected
            }
            
            if (!visited[neighbor]) {
                if (!dfs(graph, neighbor, visited, stack, recStack)) {
                    return false;
                }
            }
        }
        
        recStack[vertex] = false;
        stack.push(vertex);
        return true;
    }
    
    /**
     * Performs topological sort using Kahn's algorithm (BFS-based).
     * 
     * @param graph the directed graph
     * @return list of vertices in topological order, or empty if cycle detected
     */
    public static List<Integer> kahnSort(Graph graph) {
        int vertices = graph.getVertices();
        int[] inDegree = new int[vertices];
        List<Integer> result = new ArrayList<>();
        
        // Calculate in-degree for all vertices
        for (int i = 0; i < vertices; i++) {
            for (Graph.Edge edge : graph.getNeighbors(i)) {
                inDegree[edge.getDestination()]++;
            }
        }
        
        // Queue for vertices with in-degree 0
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < vertices; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        int count = 0;  // Count of visited vertices
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            result.add(vertex);
            count++;
            
            // Decrease in-degree for neighbors
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getDestination();
                inDegree[neighbor]--;
                
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        
        // Check if cycle exists
        if (count != vertices) {
            return new ArrayList<>();  // Cycle detected
        }
        
        return result;
    }
    
    /**
     * Checks if the graph has a cycle.
     * 
     * @param graph the directed graph
     * @return true if cycle exists, false otherwise
     */
    public static boolean hasCycle(Graph graph) {
        int vertices = graph.getVertices();
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices];
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleUtil(graph, i, visited, recStack)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private static boolean hasCycleUtil(Graph graph, int vertex, 
                                       boolean[] visited, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true;
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getDestination();
            
            if (recStack[neighbor]) {
                return true;
            }
            
            if (!visited[neighbor]) {
                if (hasCycleUtil(graph, neighbor, visited, recStack)) {
                    return true;
                }
            }
        }
        
        recStack[vertex] = false;
        return false;
    }
}
