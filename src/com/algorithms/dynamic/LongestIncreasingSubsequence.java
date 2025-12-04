package com.algorithms.dynamic;

import java.util.Arrays;

/**
 * Implementation of Longest Increasing Subsequence (LIS) algorithm.
 * 
 * Finds the length of the longest subsequence where elements are in
 * increasing order.
 * 
 * Time Complexity: O(n²) for DP approach, O(n log n) for optimized
 * Space Complexity: O(n)
 * 
 * Applications:
 * - Stock price analysis
 * - Patience sorting
 * - Box stacking problems
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class LongestIncreasingSubsequence {
    
    /**
     * Computes length of LIS using dynamic programming.
     * Time Complexity: O(n²)
     * 
     * @param arr input array
     * @return length of longest increasing subsequence
     */
    public static int compute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        
        int maxLength = 0;
        for (int length : dp) {
            maxLength = Math.max(maxLength, length);
        }
        
        return maxLength;
    }
    
    /**
     * Optimized LIS using binary search.
     * Time Complexity: O(n log n)
     * 
     * @param arr input array
     * @return length of longest increasing subsequence
     */
    public static int computeOptimized(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        
        int[] tails = new int[arr.length];
        int size = 0;
        
        for (int num : arr) {
            int left = 0, right = size;
            
            // Binary search for the position to insert/replace
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            
            tails[left] = num;
            if (left == size) {
                size++;
            }
        }
        
        return size;
    }
    
    /**
     * Returns the actual LIS.
     * 
     * @param arr input array
     * @return array containing the longest increasing subsequence
     */
    public static int[] getLIS(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        
        int n = arr.length;
        int[] dp = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);
        
        int maxLength = 1;
        int maxIndex = 0;
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i] && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                maxIndex = i;
            }
        }
        
        // Reconstruct LIS
        int[] lis = new int[maxLength];
        int index = maxIndex;
        
        for (int i = maxLength - 1; i >= 0; i--) {
            lis[i] = arr[index];
            index = parent[index];
        }
        
        return lis;
    }
}
