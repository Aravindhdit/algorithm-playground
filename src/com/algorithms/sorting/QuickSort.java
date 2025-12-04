package com.algorithms.sorting;

/**
 * Implementation of the Quick Sort algorithm.
 * 
 * Quick Sort is a divide-and-conquer algorithm that picks an element as pivot
 * and partitions the array around the picked pivot.
 * 
 * Time Complexity:
 * - Best Case: O(n log n) - when partition divides array evenly
 * - Average Case: O(n log n)
 * - Worst Case: O(n²) - when array is already sorted
 * 
 * Space Complexity: O(log n) - due to recursion stack
 * 
 * Stability: Not stable (relative order of equal elements may change)
 * In-place: Yes
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class QuickSort {
    
    /**
     * Sorts an array using the Quick Sort algorithm.
     * 
     * @param arr the array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }
    
    /**
     * Recursive helper method for Quick Sort.
     * 
     * @param arr the array to be sorted
     * @param low starting index
     * @param high ending index
     */
    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition the array and get the pivot index
            int pivotIndex = partition(arr, low, high);
            
            // Recursively sort elements before and after partition
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    
    /**
     * Partitions the array around a pivot element.
     * Uses the last element as pivot.
     * 
     * @param arr the array to partition
     * @param low starting index
     * @param high ending index
     * @return the final position of the pivot element
     */
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;  // Index of smaller element
        
        for (int j = low; j < high; j++) {
            // If current element is smaller than or equal to pivot
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        
        // Place pivot in correct position
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    /**
     * Swaps two elements in an array.
     * 
     * @param arr the array
     * @param i index of first element
     * @param j index of second element
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
