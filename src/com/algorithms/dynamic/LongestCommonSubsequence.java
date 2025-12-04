package com.algorithms.dynamic;

/**
 * Implementation of Longest Common Subsequence (LCS) algorithm.
 * 
 * LCS finds the longest subsequence common to two sequences.
 * A subsequence maintains relative order but need not be contiguous.
 * 
 * Time Complexity: O(m * n) where m, n are lengths of strings
 * Space Complexity: O(m * n) for DP table
 * 
 * Applications:
 * - Diff utilities (comparing files)
 * - DNA sequence analysis
 * - Version control systems
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class LongestCommonSubsequence {
    
    /**
     * Computes length of longest common subsequence.
     * 
     * @param s1 first string
     * @param s2 second string
     * @return length of LCS
     */
    public static int compute(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        
        int[][] dp = new int[m + 1][n + 1];
        
        // Build DP table bottom-up
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        return dp[m][n];
    }
    
    /**
     * Returns the actual LCS string.
     * 
     * @param s1 first string
     * @param s2 second string
     * @return the longest common subsequence
     */
    public static String getLCS(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        // Backtrack to find the actual LCS
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        
        return lcs.reverse().toString();
    }
    
    /**
     * Space-optimized version using only two rows.
     * Space Complexity: O(min(m, n))
     * 
     * @param s1 first string
     * @param s2 second string
     * @return length of LCS
     */
    public static int computeOptimized(String s1, String s2) {
        // Ensure s1 is the shorter string
        if (s1.length() > s2.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }
        
        int m = s1.length();
        int n = s2.length();
        
        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];
        
        for (int j = 1; j <= n; j++) {
            for (int i = 1; i <= m; i++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[i] = prev[i - 1] + 1;
                } else {
                    curr[i] = Math.max(prev[i], curr[i - 1]);
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        
        return prev[m];
    }
}
