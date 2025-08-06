package com.day3;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {9, 2, 7, 6, 5, 1};

        for (int i = 0; i < arr.length - 1; i++) {
            int first = i; // Assume the current index holds the smallest element

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[first]) {
                    first = j; // Found a smaller element at index j
                }
            }

            // Swap the smallest element with the current index
            int temp = arr[first];
            arr[first] = arr[i];
            arr[i] = temp;
        }

        // Print the sorted array
        System.out.println("Sorted array is:");
        for (int n : arr) {
            System.out.print(n + " ");
        }
    }
}
