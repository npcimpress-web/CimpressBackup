package loop;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		int num1 = sc.nextInt();

		System.out.print("Enter the second number: ");
		int num2 = sc.nextInt();

		int lcm = findLCM(num1, num2);

	}

	public static int findLCM(int a, int b) {

		int c = 0;
		int n3 = a * b;

		for (int i = 1; i <= n3; i++) {
			if ((b * i) % a == 0) {
				c = b * i;
				System.out.println("The LCM is:" + c);
				break;
			}
		}

		return c;
	}
}
