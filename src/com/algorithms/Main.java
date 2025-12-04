package com.algorithms;

import com.algorithms.sorting.*;
import com.algorithms.searching.*;
import com.algorithms.graph.*;
import com.algorithms.dynamic.*;
import com.algorithms.tree.*;
import com.algorithms.string.*;
import com.algorithms.utils.ArrayUtils;

import java.util.*;

/**
 * Main entry point for the Algorithm Playground application.
 * Provides an interactive CLI menu to explore various algorithm implementations.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   Welcome to Algorithm Playground!    ║");
        System.out.println("║   Educational Algorithm Demonstrations ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    sortingMenu();
                    break;
                case 2:
                    searchingMenu();
                    break;
                case 3:
                    graphMenu();
                    break;
                case 4:
                    dynamicProgrammingMenu();
                    break;
                case 5:
                    treeMenu();
                    break;
                case 6:
                    stringMenu();
                    break;
                case 0:
                    System.out.println("\nThank you for using Algorithm Playground!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu options.
     */
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("         ALGORITHM CATEGORIES");
        System.out.println("=".repeat(40));
        System.out.println("1. Sorting Algorithms");
        System.out.println("2. Searching Algorithms");
        System.out.println("3. Graph Algorithms");
        System.out.println("4. Dynamic Programming");
        System.out.println("5. Tree Algorithms");
        System.out.println("6. String Algorithms");
        System.out.println("0. Exit");
        System.out.print("\nEnter your choice: ");
    }
    
    /**
     * Sorting algorithms demonstration menu.
     */
    private static void sortingMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("        SORTING ALGORITHMS");
        System.out.println("-".repeat(40));
        System.out.println("1. Quick Sort");
        System.out.println("2. Merge Sort");
        System.out.println("3. Heap Sort");
        System.out.println("4. Insertion Sort");
        System.out.println("5. Bubble Sort");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        int[] arr = generateRandomArray(10);
        System.out.println("\nOriginal array: " + Arrays.toString(arr));
        
        long startTime = System.nanoTime();
        
        switch (choice) {
            case 1:
                QuickSort.sort(arr);
                System.out.println("Algorithm: Quick Sort");
                System.out.println("Time Complexity: O(n log n) average, O(n²) worst");
                break;
            case 2:
                MergeSort.sort(arr);
                System.out.println("Algorithm: Merge Sort");
                System.out.println("Time Complexity: O(n log n) guaranteed");
                break;
            case 3:
                HeapSort.sort(arr);
                System.out.println("Algorithm: Heap Sort");
                System.out.println("Time Complexity: O(n log n)");
                break;
            case 4:
                InsertionSort.sort(arr);
                System.out.println("Algorithm: Insertion Sort");
                System.out.println("Time Complexity: O(n²)");
                break;
            case 5:
                BubbleSort.sort(arr);
                System.out.println("Algorithm: Bubble Sort");
                System.out.println("Time Complexity: O(n²)");
                break;
        }
        
        long endTime = System.nanoTime();
        
        System.out.println("Sorted array:   " + Arrays.toString(arr));
        System.out.println("Time taken: " + (endTime - startTime) / 1000 + " microseconds");
        
        pauseForUser();
    }
    
    /**
     * Searching algorithms demonstration menu.
     */
    private static void searchingMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("       SEARCHING ALGORITHMS");
        System.out.println("-".repeat(40));
        System.out.println("1. Binary Search");
        System.out.println("2. Linear Search");
        System.out.println("3. Jump Search");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        int[] arr = generateSortedArray(15);
        int target = arr[new Random().nextInt(arr.length)];
        
        System.out.println("\nArray: " + Arrays.toString(arr));
        System.out.println("Searching for: " + target);
        
        long startTime = System.nanoTime();
        int result = -1;
        
        switch (choice) {
            case 1:
                result = BinarySearch.search(arr, target);
                System.out.println("Algorithm: Binary Search");
                System.out.println("Time Complexity: O(log n)");
                break;
            case 2:
                result = LinearSearch.search(arr, target);
                System.out.println("Algorithm: Linear Search");
                System.out.println("Time Complexity: O(n)");
                break;
            case 3:
                result = JumpSearch.search(arr, target);
                System.out.println("Algorithm: Jump Search");
                System.out.println("Time Complexity: O(√n)");
                break;
        }
        
        long endTime = System.nanoTime();
        
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
        System.out.println("Time taken: " + (endTime - startTime) / 1000 + " microseconds");
        
        pauseForUser();
    }
    
    /**
     * Graph algorithms demonstration menu.
     */
    private static void graphMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("        GRAPH ALGORITHMS");
        System.out.println("-".repeat(40));
        System.out.println("1. Depth-First Search (DFS)");
        System.out.println("2. Breadth-First Search (BFS)");
        System.out.println("3. Dijkstra's Shortest Path");
        System.out.println("4. Topological Sort");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        Graph graph = createSampleGraph();
        
        switch (choice) {
            case 1:
                System.out.println("\nDFS Traversal from vertex 0:");
                DFS.traverse(graph, 0);
                System.out.println("\nTime Complexity: O(V + E)");
                break;
            case 2:
                System.out.println("\nBFS Traversal from vertex 0:");
                BFS.traverse(graph, 0);
                System.out.println("\nTime Complexity: O(V + E)");
                break;
            case 3:
                System.out.println("\nDijkstra's Shortest Path from vertex 0:");
                Dijkstra.shortestPath(graph, 0);
                System.out.println("Time Complexity: O(E log V)");
                break;
            case 4:
                System.out.println("\nTopological Sort:");
                List<Integer> result = TopologicalSort.sort(graph);
                System.out.println(result);
                System.out.println("Time Complexity: O(V + E)");
                break;
        }
        
        pauseForUser();
    }
    
    /**
     * Dynamic programming demonstration menu.
     */
    private static void dynamicProgrammingMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("      DYNAMIC PROGRAMMING");
        System.out.println("-".repeat(40));
        System.out.println("1. Fibonacci Sequence");
        System.out.println("2. Longest Common Subsequence");
        System.out.println("3. 0/1 Knapsack Problem");
        System.out.println("4. Coin Change Problem");
        System.out.println("5. Longest Increasing Subsequence");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        switch (choice) {
            case 1:
                int n = 10;
                System.out.println("\nFibonacci numbers up to " + n + ":");
                for (int i = 0; i <= n; i++) {
                    System.out.print(Fibonacci.compute(i) + " ");
                }
                System.out.println("\nTime Complexity: O(n) with memoization");
                break;
            case 2:
                String s1 = "ABCDGH";
                String s2 = "AEDFHR";
                int lcs = LongestCommonSubsequence.compute(s1, s2);
                System.out.println("\nString 1: " + s1);
                System.out.println("String 2: " + s2);
                System.out.println("LCS Length: " + lcs);
                System.out.println("Time Complexity: O(m * n)");
                break;
            case 3:
                int[] weights = {1, 3, 4, 5};
                int[] values = {1, 4, 5, 7};
                int capacity = 7;
                int maxValue = Knapsack.solve(weights, values, capacity);
                System.out.println("\nWeights: " + Arrays.toString(weights));
                System.out.println("Values: " + Arrays.toString(values));
                System.out.println("Capacity: " + capacity);
                System.out.println("Maximum Value: " + maxValue);
                System.out.println("Time Complexity: O(n * W)");
                break;
            case 4:
                int[] coins = {1, 5, 10, 25};
                int amount = 63;
                int minCoins = CoinChange.minCoins(coins, amount);
                System.out.println("\nCoins: " + Arrays.toString(coins));
                System.out.println("Amount: " + amount);
                System.out.println("Minimum Coins: " + minCoins);
                System.out.println("Time Complexity: O(n * amount)");
                break;
            case 5:
                int[] arr = {10, 22, 9, 33, 21, 50, 41, 60};
                int lis = LongestIncreasingSubsequence.compute(arr);
                System.out.println("\nArray: " + Arrays.toString(arr));
                System.out.println("LIS Length: " + lis);
                System.out.println("Time Complexity: O(n²) or O(n log n)");
                break;
        }
        
        pauseForUser();
    }
    
    /**
     * Tree algorithms demonstration menu.
     */
    private static void treeMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("        TREE ALGORITHMS");
        System.out.println("-".repeat(40));
        System.out.println("1. Binary Search Tree Operations");
        System.out.println("2. Tree Traversals");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        BinarySearchTree bst = new BinarySearchTree();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        
        System.out.println("\nInserting values: " + Arrays.toString(values));
        for (int val : values) {
            bst.insert(val);
        }
        
        switch (choice) {
            case 1:
                System.out.println("\nBST Operations:");
                System.out.println("Search 40: " + bst.search(40));
                System.out.println("Search 25: " + bst.search(25));
                System.out.println("Time Complexity: O(log n) average, O(n) worst");
                break;
            case 2:
                System.out.println("\nTree Traversals:");
                System.out.print("Inorder:   ");
                bst.inorderTraversal();
                System.out.print("\nPreorder:  ");
                bst.preorderTraversal();
                System.out.print("\nPostorder: ");
                bst.postorderTraversal();
                System.out.println("\n\nTime Complexity: O(n)");
                break;
        }
        
        pauseForUser();
    }
    
    /**
     * String algorithms demonstration menu.
     */
    private static void stringMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("       STRING ALGORITHMS");
        System.out.println("-".repeat(40));
        System.out.println("1. KMP Pattern Matching");
        System.out.println("2. Rabin-Karp Algorithm");
        System.out.println("0. Back to Main Menu");
        System.out.print("\nEnter your choice: ");
        
        int choice = getIntInput();
        if (choice == 0) return;
        
        String text = "ABABDABACDABABCABAB";
        String pattern = "ABABCABAB";
        
        System.out.println("\nText:    " + text);
        System.out.println("Pattern: " + pattern);
        
        switch (choice) {
            case 1:
                int kmpResult = KMP.search(text, pattern);
                System.out.println("\nKMP Pattern Matching:");
                if (kmpResult != -1) {
                    System.out.println("Pattern found at index: " + kmpResult);
                } else {
                    System.out.println("Pattern not found");
                }
                System.out.println("Time Complexity: O(n + m)");
                break;
            case 2:
                int rkResult = RabinKarp.search(text, pattern);
                System.out.println("\nRabin-Karp Algorithm:");
                if (rkResult != -1) {
                    System.out.println("Pattern found at index: " + rkResult);
                } else {
                    System.out.println("Pattern not found");
                }
                System.out.println("Time Complexity: O(n + m) average");
                break;
        }
        
        pauseForUser();
    }
    
    // Utility methods
    
    private static int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
    
    private static void pauseForUser() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine(); // Consume newline
        scanner.nextLine(); // Wait for user
    }
    
    private static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100);
        }
        return arr;
    }
    
    private static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i * 5;
        }
        return arr;
    }
    
    private static Graph createSampleGraph() {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        return graph;
    }
}
