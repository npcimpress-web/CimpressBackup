package Array;

import java.util.Scanner;

public class Prog2 {
//Take 10 integer inputs from user and store them in an array. 
	// Again ask user to give a number. Now, tell user whether that number is
	// present in array or not.
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int z[] = new int[10];

		for (int i = 0; i < z.length; i++) {

			System.out.println("Print the value of Z[" + i + "]");

			z[i] = sc.nextInt();
		}

		for (int i = 0; i < z.length; i++) {

			System.out.println("the value of Z[" + i + "] is " + z[i]);

		}
		System.out.println("Enter a number to search:");

		int searchNumber = sc.nextInt();

		boolean found = false;

		// Check if the number is present in the array
		for (int i = 0; i < 10; i++) {
			if (z[i] == searchNumber) {
				found = true;
				break;
			}
		}

		if (found) {
			System.out.println(searchNumber + " is present in the array.");
		} else {
			System.out.println(searchNumber + " is not present in the array.");
		}

	}
}
