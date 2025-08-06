package com.day3;

public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = {9, 2, 7, 6, 5, 1};

		// Outer loop for each pass
		for (int i = 0; i < arr.length - 1; i++) {

			// Inner loop for comparisons in each pass
			for (int j = 0; j < arr.length - i - 1; j++) {

				// If current element is greater than next, swap them
				if (arr[j] > arr[j + 1]) {
					// Swapping logic
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
			// At the end of each pass, the largest unsorted element is placed at the correct position
		}

		// Printing the sorted array
		System.out.println("Sorted array is:");
		for (int n : arr) {
			System.out.println(n + "");
		}
	}
}
