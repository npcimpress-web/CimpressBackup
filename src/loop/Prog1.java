package loop;

import java.util.Scanner;

public class Prog1 {

	public static void main(String[] args) {

		System.out.println("Please enter your input");

		Scanner sc = new Scanner(System.in);
		int sum = 0;
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter a number");
			sum = sum + sc.nextInt();

		}
		System.out.println("The sum is" + sum);

	}

}
