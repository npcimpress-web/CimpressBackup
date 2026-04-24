package DecideIfOrElse;

import java.util.Scanner;

public class prog5 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter your marks  below");

		int m = sc.nextInt();

		if (m < 25) {
			System.out.println("F");

		} else if ((m > 25) && (m < 45)) {
			System.out.println("E");

		}

		else if ((m > 45) && (m < 50)) {
			System.out.println("D");

		} else if ((m > 50) && (m < 60)) {
			System.out.println("C");

		}

		else if ((m > 60) && (m < 80)) {
			System.out.println("B");

		}

		else if (m > 80) {
			System.out.println("A");

		}

	}
}
