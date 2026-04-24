package Array;

import java.util.Scanner;

public class Prog1 {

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

	}
}
