package com.algorithms.searching;

/**
 * Implementation of the Jump Search algorithm.
 * 
 * Jump Search works on sorted arrays by jumping ahead by fixed steps
 * and then performing a linear search in the identified block.
 * 
 * Time Complexity:
 * - Best Case: O(1)
 * - Average Case: O(√n)
 * - Worst Case: O(√n)
 * 
 * Space Complexity: O(1)
 * 
 * Precondition: Array must be sorted
 * 
 * Better than linear search, worse than binary search.
 * Optimal jump size is √n.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class JumpSearch {
    
    /**
     * Searches for a target value in a sorted array using jump search.
     * 
     * @param arr the sorted array to search
     * @param target the value to find
     * @return index of target if found, -1 otherwise
     */
    public static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        
        int n = arr.length;
        int step = (int) Math.sqrt(n);  // Optimal block size
        int prev = 0;
        
        // Jump to find the block where element may be present
        while (arr[Math.min(step, n) - 1] < target) {
            prev = step;
            step += (int) Math.sqrt(n);
            
            // If we've reached beyond array, element not present
            if (prev >= n) {
                return -1;
            }
        }
        
        // Linear search in the identified block
        while (arr[prev] < target) {
            prev++;
            
            // If we reached next block or end of array
            if (prev == Math.min(step, n)) {
                return -1;
            }
        }
        
        // If element is found
        if (arr[prev] == target) {
            return prev;
        }
        
        return -1;
    }
}
