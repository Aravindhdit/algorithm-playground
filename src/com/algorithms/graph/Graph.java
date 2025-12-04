package com.algorithms.graph;

import java.util.*;

/**
 * Represents a graph data structure using adjacency list representation.
 * Supports both directed and undirected graphs.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class Graph {
    private int vertices;
    private List<List<Edge>> adjacencyList;
    private boolean directed;
    
    /**
     * Creates an undirected graph with specified number of vertices.
     * 
     * @param vertices number of vertices in the graph
     */
    public Graph(int vertices) {
        this(vertices, false);
    }
    
    /**
     * Creates a graph with specified number of vertices and direction.
     * 
     * @param vertices number of vertices in the graph
     * @param directed true for directed graph, false for undirected
     */
    public Graph(int vertices, boolean directed) {
        this.vertices = vertices;
        this.directed = directed;
        this.adjacencyList = new ArrayList<>(vertices);
        
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }
    
    /**
     * Adds an unweighted edge to the graph.
     * 
     * @param source source vertex
     * @param destination destination vertex
     */
    public void addEdge(int source, int destination) {
        addEdge(source, destination, 1);
    }
    
    /**
     * Adds a weighted edge to the graph.
     * 
     * @param source source vertex
     * @param destination destination vertex
     * @param weight edge weight
     */
    public void addEdge(int source, int destination, int weight) {
        adjacencyList.get(source).add(new Edge(destination, weight));
        
        if (!directed) {
            adjacencyList.get(destination).add(new Edge(source, weight));
        }
    }
    
    /**
     * Gets the adjacency list for a vertex.
     * 
     * @param vertex the vertex
     * @return list of edges from the vertex
     */
    public List<Edge> getNeighbors(int vertex) {
        return adjacencyList.get(vertex);
    }
    
    /**
     * Gets the number of vertices in the graph.
     * 
     * @return number of vertices
     */
    public int getVertices() {
        return vertices;
    }
    
    /**
     * Checks if the graph is directed.
     * 
     * @return true if directed, false otherwise
     */
    public boolean isDirected() {
        return directed;
    }
    
    /**
     * Represents an edge in the graph.
     */
    public static class Edge {
        int destination;
        int weight;
        
        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
        
        public int getDestination() {
            return destination;
        }
        
        public int getWeight() {
            return weight;
        }
    }
}
