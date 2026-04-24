package loop;

import java.util.Scanner;

public class Prog2bc {
	public static void main(String[] args) {
//		int n = 5;
//		// Upper half of the pattern
//		for (int i = 1; i <= n; i += 2) {
//			for (int j = 1; j <= n - i; j += 2) {
//				System.out.print(" ");
//			}
//
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*");
//			}
//
//			for (int j = 1; j <= n - i; j++) {
//				System.out.print(" ");
//			}
//
//			System.out.println();
//		}
//
//		// Lower half of the pattern
//		for (int i = n - 2; i >= 1; i -= 2) {
//			for (int j = 1; j <= n - i; j += 2) {
//				System.out.print(" ");
//			}
//
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*");
//			}
//
//			for (int j = 1; j <= n - i; j++) {
//				System.out.print(" ");
//			}
//
//			System.out.println();

//		for (int i = 1; i <= 5; i++) {
//			for (int s = 1; s <= 5 - i; s++) {
//				System.out.print(" ");
//			}
//			for (int j = 1; j <= i * 2 - 1; j++) {
//				System.out.print("*");
//			}
//
//			System.out.println();
//		}

//		for (int i = 1; i <= 3; i++) {
//			for (int s = 1; s <= 3 - i; s++) {
//				System.out.print(" ");
//			}
//			for (int j = 1; j <= i * 2 - 1; j++) {
//				System.out.print("*");
//			}
//
//			System.out.println();
//		}
//		
//		for (int i = 2; i >= 1; i--) {
//			for (int s = 1; s <= 3 - i; s++) {
//				System.out.print(" ");
//			}
//			for (int j = 1; j <= i * 2 - 1; j++) {
//				System.out.print("*");
//			}
//
//			System.out.println();
//		}

		for (int i = 4; i >= 1; i--) {
			for (int s = 1; s <= 4 - i; s++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i * 2 - 1; j++) {
				if (j % 2 == 0) {
					System.out.print("0");
				} else {
					System.out.print("1");
				}

			}
			System.out.println();

		}
	}
}
