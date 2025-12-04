package com.algorithms.sorting;

/**
 * Implementation of the Bubble Sort algorithm.
 * 
 * Bubble Sort repeatedly steps through the list, compares adjacent elements
 * and swaps them if they are in the wrong order.
 * 
 * Time Complexity:
 * - Best Case: O(n) - with optimization, when array is sorted
 * - Average Case: O(n²)
 * - Worst Case: O(n²)
 * 
 * Space Complexity: O(1)
 * 
 * Stability: Stable
 * In-place: Yes
 * 
 * Note: Primarily used for educational purposes.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class BubbleSort {
    
    /**
     * Sorts an array using the Bubble Sort algorithm.
     * Includes optimization to stop early if array becomes sorted.
     * 
     * @param arr the array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            // Last i elements are already in place
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // If no swapping occurred, array is sorted
            if (!swapped) {
                break;
            }
        }
    }
}
