package Array;

import java.util.Scanner;

public class Prog9A {

	public static void main(String[] args) {
		// Take an array of 10 elements. Split it into middle and store the elements in
		// two dfferent arrays. E.g.-
		// INITIAL array :
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

		int splitIndex = 5; // Index to split the array

		int[] arr1 = new int[splitIndex];
		int[] arr2 = new int[arr.length - splitIndex];

		for (int i = 0; i < arr.length; i++) {
			if (i < splitIndex) {
				arr1[i] = arr[i];
			} else {
				arr2[i - splitIndex] = arr[i];
			}
		}

		System.out.println("Original array:");
		printArray(arr);
		System.out.println("First array (arr1):");
		printArray(arr1);
		System.out.println("Second array (arr2):");
		printArray(arr2);
	}

	public static void printArray(int[] arr) {
		for (int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();
	}
}
