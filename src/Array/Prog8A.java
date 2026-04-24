package Array;

import java.util.Scanner;

public class Prog8A {

	public static void main(String[] args) {
		// Write a program to check if elements of an array are same or not it read from
		// front or back
		System.out.println("Enter Size");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int arr[] = new int[size];

		for (int i = 0; i < size; i++) {

			System.out.println("Print the value of array[" + i + "]");

			arr[i] = sc.nextInt();

		}

		boolean SameFromFrontBack = true;
		int i = 0;
		int j = size - 1;

		while (i < j) {

			if (arr[i] != arr[j]) {
				SameFromFrontBack = false;
				break;
			}

			i++;
			j--;
		}

		if (SameFromFrontBack) {
			System.out.println("The arrays are same");
		} else {
			System.out.println("The arrays are not same");

		}

	}

}
