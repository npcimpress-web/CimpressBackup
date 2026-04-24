package Array;

import java.util.Scanner;

public class Prog7 {
//Initialize and print all elements of a 2D array.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];

		for (int i = 0; i < arr.length; i++) {

			System.out.println("Print the value of array[" + i + "]");

			arr[i] = sc.nextInt();

		}
		int AssumedMax = arr[0];
		int AssumedMin = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > AssumedMax) {

				AssumedMax = arr[i];

			}
			if (arr[i] < AssumedMin) {
				AssumedMin = arr[i];

			}

		}

		System.out.println();

		System.out.println("The Max element out of array is: " + AssumedMax);
		System.out.println("The Min element out of array is: " + AssumedMin);

	}
}