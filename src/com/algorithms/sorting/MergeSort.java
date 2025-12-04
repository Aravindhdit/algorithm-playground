package com.algorithms.sorting;

/**
 * Implementation of the Merge Sort algorithm.
 * 
 * Merge Sort is a divide-and-conquer algorithm that divides the array into
 * two halves, recursively sorts them, and then merges the sorted halves.
 * 
 * Time Complexity:
 * - Best Case: O(n log n)
 * - Average Case: O(n log n)
 * - Worst Case: O(n log n)
 * 
 * Space Complexity: O(n) - requires additional array for merging
 * 
 * Stability: Stable (maintains relative order of equal elements)
 * In-place: No
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class MergeSort {
    
    /**
     * Sorts an array using the Merge Sort algorithm.
     * 
     * @param arr the array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int[] temp = new int[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }
    
    /**
     * Recursive helper method for Merge Sort.
     * 
     * @param arr the array to be sorted
     * @param temp temporary array for merging
     * @param left starting index
     * @param right ending index
     */
    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Sort first and second halves
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);
            
            // Merge the sorted halves
            merge(arr, temp, left, mid, right);
        }
    }
    
    /**
     * Merges two sorted subarrays.
     * First subarray is arr[left..mid]
     * Second subarray is arr[mid+1..right]
     * 
     * @param arr the array containing both subarrays
     * @param temp temporary array for merging
     * @param left starting index of first subarray
     * @param mid ending index of first subarray
     * @param right ending index of second subarray
     */
    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        // Copy data to temp array
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }
        
        int i = left;      // Initial index of first subarray
        int j = mid + 1;   // Initial index of second subarray
        int k = left;      // Initial index of merged array
        
        // Merge the temp arrays back into arr[left..right]
        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                arr[k++] = temp[i++];
            } else {
                arr[k++] = temp[j++];
            }
        }
        
        // Copy remaining elements of left subarray, if any
        while (i <= mid) {
            arr[k++] = temp[i++];
        }
        
        // Copy remaining elements of right subarray, if any
        while (j <= right) {
            arr[k++] = temp[j++];
        }
    }
}
