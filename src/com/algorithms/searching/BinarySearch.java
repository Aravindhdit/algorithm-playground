package com.algorithms.searching;

/**
 * Implementation of the Binary Search algorithm.
 * 
 * Binary Search finds the position of a target value within a sorted array.
 * It compares the target value to the middle element of the array.
 * 
 * Time Complexity:
 * - Best Case: O(1) - target is at middle
 * - Average Case: O(log n)
 * - Worst Case: O(log n)
 * 
 * Space Complexity: O(1) for iterative, O(log n) for recursive
 * 
 * Precondition: Array must be sorted
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class BinarySearch {
    
    /**
     * Searches for a target value in a sorted array using binary search.
     * Iterative implementation.
     * 
     * @param arr the sorted array to search
     * @param target the value to find
     * @return index of target if found, -1 otherwise
     */
    public static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;  // Prevents overflow
            
            if (arr[mid] == target) {
                return mid;
            }
            
            if (arr[mid] < target) {
                left = mid + 1;  // Search right half
            } else {
                right = mid - 1;  // Search left half
            }
        }
        
        return -1;  // Target not found
    }
    
    /**
     * Recursive implementation of binary search.
     * 
     * @param arr the sorted array to search
     * @param target the value to find
     * @param left starting index
     * @param right ending index
     * @return index of target if found, -1 otherwise
     */
    public static int searchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid;
        }
        
        if (arr[mid] < target) {
            return searchRecursive(arr, target, mid + 1, right);
        } else {
            return searchRecursive(arr, target, left, mid - 1);
        }
    }
}
