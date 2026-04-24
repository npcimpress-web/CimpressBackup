package DecideIfOrElse;

import java.util.Scanner;

public class prog6 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter your ages  below");

		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println("a is oldest");

		} else if (b > a && b > c) {
			System.out.println("b is oldest");

		} else {
			System.out.println("c is olsest");
		}

	}
}
