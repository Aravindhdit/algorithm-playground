package com.algorithms.utils;

import java.util.Random;

/**
 * Utility class for array operations.
 * 
 * @author Algorithm Playground
 * @version 1.0
 */
public class ArrayUtils {
    
    private static final Random random = new Random();
    
    /**
     * Generates a random array of integers.
     * 
     * @param size size of the array
     * @param maxValue maximum value for elements
     * @return array of random integers
     */
    public static int[] generateRandomArray(int size, int maxValue) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(maxValue);
        }
        return arr;
    }
    
    /**
     * Generates a sorted array of integers.
     * 
     * @param size size of the array
     * @return sorted array
     */
    public static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }
    
    /**
     * Checks if an array is sorted in ascending order.
     * 
     * @param arr the array to check
     * @return true if sorted, false otherwise
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Prints an array.
     * 
     * @param arr the array to print
     */
    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
    
    /**
     * Swaps two elements in an array.
     * 
     * @param arr the array
     * @param i first index
     * @param j second index
     */
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    /**
     * Copies an array.
     * 
     * @param arr the source array
     * @return copy of the array
     */
    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        System.arraycopy(arr, 0, copy, 0, arr.length);
        return copy;
    }
}
