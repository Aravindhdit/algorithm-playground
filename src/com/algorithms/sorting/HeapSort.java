package com.algorithms.sorting;

/**
 * Implementation of the Heap Sort algorithm.
 * 
 * Heap Sort uses a binary heap data structure to sort elements.
 * It first builds a max heap, then repeatedly extracts the maximum element.
 * 
 * Time Complexity:
 * - Best Case: O(n log n)
 * - Average Case: O(n log n)
 * - Worst Case: O(n log n)
 * 
 * Space Complexity: O(1) - sorts in-place
 * 
 * Stability: Not stable
 * In-place: Yes
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class HeapSort {
    
    /**
     * Sorts an array using the Heap Sort algorithm.
     * 
     * @param arr the array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        
        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        
        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            swap(arr, 0, i);
            
            // Heapify the reduced heap
            heapify(arr, i, 0);
        }
    }
    
    /**
     * Maintains the max heap property for a subtree.
     * 
     * @param arr the array representing the heap
     * @param heapSize size of the heap
     * @param rootIndex index of the root of the subtree
     */
    private static void heapify(int[] arr, int heapSize, int rootIndex) {
        int largest = rootIndex;
        int left = 2 * rootIndex + 1;
        int right = 2 * rootIndex + 2;
        
        // If left child is larger than root
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        
        // If right child is larger than largest so far
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        
        // If largest is not root
        if (largest != rootIndex) {
            swap(arr, rootIndex, largest);
            
            // Recursively heapify the affected subtree
            heapify(arr, heapSize, largest);
        }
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
