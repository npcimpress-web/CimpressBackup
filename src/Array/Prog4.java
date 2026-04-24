package Array;

import java.util.Scanner;

public class Prog4 {
//Take 10 integer inputs from user and store them in an array. Now, copy all the elements in an another array but in reverse order.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int z[] = new int[10];

		for (int i = 0; i < z.length; i++) {

			System.out.println("Print the value of Z[" + i + "]");

			z[i] = sc.nextInt();
		}

		int y[] = new int[10];

		for (int i = z.length - 1; i >= 0; i--) {

			y[i] = z[i];

			System.out.println("Print the value of Y[" + i + "]" + y[i]);

		}
	}
}
