package loop;

import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		int num1 = sc.nextInt();

		System.out.print("Enter the second number: ");
		int num2 = sc.nextInt();

		int GCD = findGCD(num1, num2);

	}

	public static int findGCD(int a, int b) {

		int max = 0;
		int min = 0;
		int c = 0;

		if (a > b) {
			max = a;
			min = b;
		} else {
			max = b;
			min = a;
		}

		for (int i = min; i >= 1; i--) {

			if (min % i == 0 && max % i == 0) {
				c = i;
				System.out.println("The GCD is:" + i);
				break;
			}
		}

		return c;
	}
}