package com.algorithms.string;

/**
 * Implementation of Knuth-Morris-Pratt (KMP) pattern matching algorithm.
 * 
 * KMP efficiently searches for occurrences of a pattern in a text by
 * preprocessing the pattern to avoid unnecessary comparisons.
 * 
 * Time Complexity: O(n + m) where n is text length, m is pattern length
 * Space Complexity: O(m) for the LPS array
 * 
 * Better than naive pattern matching which is O(n * m).
 * 
 * Applications:
 * - Text editors (find/replace)
 * - DNA sequence matching
 * - Plagiarism detection
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class KMP {
    
    /**
     * Searches for pattern in text using KMP algorithm.
     * 
     * @param text the text to search in
     * @param pattern the pattern to search for
     * @return index of first occurrence, or -1 if not found
     */
    public static int search(String text, String pattern) {
        if (pattern == null || pattern.isEmpty()) {
            return 0;
        }
        
        if (text == null || text.isEmpty()) {
            return -1;
        }
        
        int n = text.length();
        int m = pattern.length();
        
        // Build LPS (Longest Proper Prefix which is also Suffix) array
        int[] lps = computeLPS(pattern);
        
        int i = 0;  // Index for text
        int j = 0;  // Index for pattern
        
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
            
            if (j == m) {
                return i - j;  // Pattern found
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        
        return -1;  // Pattern not found
    }
    
    /**
     * Finds all occurrences of pattern in text.
     * 
     * @param text the text to search in
     * @param pattern the pattern to search for
     * @return array of indices where pattern occurs
     */
    public static int[] searchAll(String text, String pattern) {
        if (pattern == null || pattern.isEmpty() || text == null || text.isEmpty()) {
            return new int[0];
        }
        
        int n = text.length();
        int m = pattern.length();
        int[] lps = computeLPS(pattern);
        
        java.util.List<Integer> matches = new java.util.ArrayList<>();
        int i = 0, j = 0;
        
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
            
            if (j == m) {
                matches.add(i - j);
                j = lps[j - 1];
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        
        return matches.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * Computes the Longest Proper Prefix which is also Suffix (LPS) array.
     * This array is used to skip unnecessary comparisons.
     * 
     * @param pattern the pattern string
     * @return LPS array
     */
    private static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int length = 0;  // Length of previous longest prefix suffix
        int i = 1;
        
        lps[0] = 0;  // LPS[0] is always 0
        
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
    }
}
