package Ownmethods;

import java.util.Scanner;

public class Prog7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int num = sc.nextInt();

		System.out.println(isPrime(num));

	}

	private static boolean isPrime(int num) {

		boolean prime = true;
		if (num > 1) {

			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					prime = false;

					break;
				}

			}
		} else {
			prime = false;
		}

		return prime;

	}
}