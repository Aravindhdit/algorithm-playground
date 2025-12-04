package com.algorithms.string;

/**
 * Implementation of Rabin-Karp pattern matching algorithm.
 * 
 * Rabin-Karp uses rolling hash to efficiently search for pattern in text.
 * It's particularly efficient for multiple pattern searches.
 * 
 * Time Complexity:
 * - Average: O(n + m)
 * - Worst: O(n * m) with many hash collisions
 * 
 * Space Complexity: O(1)
 * 
 * Applications:
 * - Plagiarism detection
 * - Multiple pattern search
 * - String matching in large texts
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class RabinKarp {
    
    private static final int PRIME = 101;  // A prime number for hashing
    
    /**
     * Searches for pattern in text using Rabin-Karp algorithm.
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
        
        if (m > n) {
            return -1;
        }
        
        long patternHash = hash(pattern, m);
        long textHash = hash(text.substring(0, m), m);
        long h = 1;
        
        // Calculate h = pow(256, m-1) % PRIME
        for (int i = 0; i < m - 1; i++) {
            h = (h * 256) % PRIME;
        }
        
        // Slide the pattern over text one by one
        for (int i = 0; i <= n - m; i++) {
            // Check if hash values match
            if (patternHash == textHash) {
                // Verify character by character to handle hash collisions
                if (text.substring(i, i + m).equals(pattern)) {
                    return i;
                }
            }
            
            // Calculate hash for next window
            if (i < n - m) {
                textHash = recalculateHash(text, i, i + m, textHash, m, h);
            }
        }
        
        return -1;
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
        
        if (m > n) {
            return new int[0];
        }
        
        java.util.List<Integer> matches = new java.util.ArrayList<>();
        
        long patternHash = hash(pattern, m);
        long textHash = hash(text.substring(0, m), m);
        long h = 1;
        
        for (int i = 0; i < m - 1; i++) {
            h = (h * 256) % PRIME;
        }
        
        for (int i = 0; i <= n - m; i++) {
            if (patternHash == textHash) {
                if (text.substring(i, i + m).equals(pattern)) {
                    matches.add(i);
                }
            }
            
            if (i < n - m) {
                textHash = recalculateHash(text, i, i + m, textHash, m, h);
            }
        }
        
        return matches.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * Computes hash value for a string.
     * 
     * @param str the string
     * @param length length of string
     * @return hash value
     */
    private static long hash(String str, int length) {
        long hash = 0;
        
        for (int i = 0; i < length; i++) {
            hash = (hash * 256 + str.charAt(i)) % PRIME;
        }
        
        return hash;
    }
    
    /**
     * Recalculates hash using rolling hash technique.
     * Removes old character and adds new character.
     * 
     * @param text the text
     * @param oldIndex index of old character to remove
     * @param newIndex index of new character to add
     * @param oldHash previous hash value
     * @param patternLength length of pattern
     * @param h power value
     * @return new hash value
     */
    private static long recalculateHash(String text, int oldIndex, int newIndex,
                                       long oldHash, int patternLength, long h) {
        long newHash = oldHash;
        
        // Remove old character
        newHash = (newHash - text.charAt(oldIndex) * h) % PRIME;
        
        // Add new character
        newHash = (newHash * 256 + text.charAt(newIndex)) % PRIME;
        
        // Handle negative hash
        if (newHash < 0) {
            newHash += PRIME;
        }
        
        return newHash;
    }
}
