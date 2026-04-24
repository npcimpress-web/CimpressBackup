package DecideIfOrElse;

import java.util.Scanner;

public class prog7 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter your value below");

		int x = sc.nextInt();

		if (x < 0) {
			System.out.println("The absolute value of a is:" + (-1 * x));
		} else {
			System.out.println("The absolute value" + x);
		}
	}
}
