package Array;

import java.util.Scanner;

public class Prog8 {

	public static void main(String[] args) {
    //Write a program to check if elements of an array are same or not it read from front or back
		Scanner sc = new Scanner(System.in);
		int z[] = new int[10];
		int y[] = new int[10];

		for (int i = 0; i < z.length; i++) {

			System.out.println("Print the value of Z[" + i + "]");

			z[i] = sc.nextInt();
		}

		for (int i = z.length - 1; i >= 0; i--) {

			y[i] = z[i];

			System.out.println(y[i]);
			System.out.println();


		}
		boolean sameArrays = true;
		for (int i = 0; i < z.length; i++) {
			if (z[i] != y[i]) {
				sameArrays = false;
				break;
			}
		}

		if (sameArrays) {
			System.out.println("The original and reversed arrays are the same.");
		} else {
			System.out.println("The original and reversed arrays are different.");
		}

	}

}
