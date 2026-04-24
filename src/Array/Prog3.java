package Array;

import java.util.Scanner;

public class Prog3 {
//Take 20 integer inputs from user and print the following:
//	number of positive numbers
//	number of negative numbers
//	number of odd numbers
//	number of even numbers
//	number of 0s.
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int z[] = new int[20];

		int pos = 0;
		int neg = 0;
		int odd = 0;
		int even = 0;
		int zeros = 0;

		for (int i = 0; i < z.length; i++) {

			System.out.println("Print the value of Z[" + i + "]");

			z[i] = sc.nextInt();

			if (z[i] > 0) {
				pos++;
			}
			if (z[i] < 0) {
				neg++;
			}

			if (z[i] % 2 == 0) {
				even++;
			}

			if (z[i] % 2 != 0) {
				odd++;
			}
			if (z[i] == 0) {
				zeros++;
			}

		}

		System.out.println("Number of Postives " +pos);
		System.out.println("Number of Negatives " +neg);
		System.out.println("Number of odd " +odd);
		System.out.println("Number of even " +even);
		System.out.println("Number of zeros " +zeros);

	}

}
