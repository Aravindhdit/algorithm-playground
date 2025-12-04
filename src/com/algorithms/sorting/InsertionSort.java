package com.algorithms.sorting;

/**
 * Implementation of the Insertion Sort algorithm.
 * 
 * Insertion Sort builds the final sorted array one item at a time.
 * It is efficient for small data sets and nearly sorted arrays.
 * 
 * Time Complexity:
 * - Best Case: O(n) - when array is already sorted
 * - Average Case: O(n²)
 * - Worst Case: O(n²) - when array is reverse sorted
 * 
 * Space Complexity: O(1)
 * 
 * Stability: Stable
 * In-place: Yes
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class InsertionSort {
    
    /**
     * Sorts an array using the Insertion Sort algorithm.
     * 
     * @param arr the array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            
            arr[j + 1] = key;
        }
    }
}
