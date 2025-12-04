package com.algorithms.dynamic;

/**
 * Implementation of 0/1 Knapsack problem using dynamic programming.
 * 
 * Given weights and values of n items, put these items in a knapsack of
 * capacity W to get the maximum total value.
 * 
 * Time Complexity: O(n * W) where n is items and W is capacity
 * Space Complexity: O(n * W) for DP table
 * 
 * Applications:
 * - Resource allocation
 * - Budget optimization
 * - Cargo loading
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class Knapsack {
    
    /**
     * Solves 0/1 Knapsack problem.
     * 
     * @param weights array of item weights
     * @param values array of item values
     * @param capacity knapsack capacity
     * @return maximum value achievable
     */
    public static int solve(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        // Build DP table bottom-up
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                // If current item's weight is more than capacity, skip it
                if (weights[i - 1] > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    // Max of including or excluding current item
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );
                }
            }
        }
        
        return dp[n][capacity];
    }
    
    /**
     * Space-optimized version using 1D array.
     * Space Complexity: O(W)
     * 
     * @param weights array of item weights
     * @param values array of item values
     * @param capacity knapsack capacity
     * @return maximum value achievable
     */
    public static int solveOptimized(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];
        
        for (int i = 0; i < n; i++) {
            // Traverse from right to left to avoid using updated values
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], values[i] + dp[w - weights[i]]);
            }
        }
        
        return dp[capacity];
    }
    
    /**
     * Returns the items included in the optimal solution.
     * 
     * @param weights array of item weights
     * @param values array of item values
     * @param capacity knapsack capacity
     * @return array indicating which items are included (1) or not (0)
     */
    public static int[] getSelectedItems(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );
                }
            }
        }
        
        // Backtrack to find selected items
        int[] selected = new int[n];
        int w = capacity;
        
        for (int i = n; i > 0 && w > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selected[i - 1] = 1;
                w -= weights[i - 1];
            }
        }
        
        return selected;
    }
}
