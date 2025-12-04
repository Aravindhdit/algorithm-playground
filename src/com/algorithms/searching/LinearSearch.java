package com.algorithms.searching;

/**
 * Implementation of the Linear Search algorithm.
 * 
 * Linear Search sequentially checks each element until a match is found
 * or the whole list has been searched.
 * 
 * Time Complexity:
 * - Best Case: O(1) - target is first element
 * - Average Case: O(n)
 * - Worst Case: O(n) - target is last or not present
 * 
 * Space Complexity: O(1)
 * 
 * Works on both sorted and unsorted arrays.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class LinearSearch {
    
    /**
     * Searches for a target value in an array using linear search.
     * 
     * @param arr the array to search
     * @param target the value to find
     * @return index of target if found, -1 otherwise
     */
    public static int search(int[] arr, int target) {
        if (arr == null) {
            return -1;
        }
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        
        return -1;  // Target not found
    }
}
