package com.algorithms.dynamic;

/**
 * Implementation of Fibonacci sequence using dynamic programming.
 * 
 * Time Complexity: O(n) with memoization
 * Space Complexity: O(n) for memoization array
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class Fibonacci {
    
    /**
     * Computes nth Fibonacci number using memoization.
     * 
     * @param n the position in Fibonacci sequence
     * @return nth Fibonacci number
     */
    public static long compute(int n) {
        if (n <= 1) return n;
        
        long[] memo = new long[n + 1];
        memo[0] = 0;
        memo[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            memo[i] = memo[i - 1] + memo[i - 2];
        }
        
        return memo[n];
    }
    
    /**
     * Space-optimized version using only two variables.
     * Space Complexity: O(1)
     * 
     * @param n the position in Fibonacci sequence
     * @return nth Fibonacci number
     */
    public static long computeOptimized(int n) {
        if (n <= 1) return n;
        
        long prev = 0, curr = 1;
        
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        
        return curr;
    }
}
