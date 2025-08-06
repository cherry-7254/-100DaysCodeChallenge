package com.day3;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {9,2,7,4,6,3,5,1};

        // Outer loop for each pass starting from second element
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i]; // Current element to be inserted
            int j = i - 1;

            // Move elements that are greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j]; // Shift right
                j--;
            }

            // Insert the key at correct position
            arr[j + 1] = key;
        }

        // Printing sorted array
        System.out.println("Sorted array is:");
        for (int n : arr) {
            System.out.print(n + " ");
        }
    }
}
