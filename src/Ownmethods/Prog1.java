package Ownmethods;

import java.util.Scanner;

public class Prog1 {
//Define two methods to print the maximum and the minimum number respectively among three numbers entered by user using java


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		int num1 = sc.nextInt();

		System.out.print("Enter the second number: ");
		int num2 = sc.nextInt();

		System.out.print("Enter the third number: ");
		int num3 = sc.nextInt();

		findMaxNum(num1, num2, num3);
		findMinNum(num1, num2, num3);
        
		//Approach2
		//findMaxMin(num1, num2, num3);


	}

	private static void findMaxNum(int num1, int num2, int num3) {
		if (num1 > num2 && num1 > num3) {
			System.out.println(num1 + ":is max out of 3");
		} else if (num2 > num1 && num2 > num3) {
			System.out.println(num2 + ":is max out of 3");

		} else {
			System.out.println(num3 + ":is max out of 3");

		}
	}

	private static void findMinNum(int num1, int num2, int num3) {
		if (num1 < num2 && num1 < num3) {
			System.out.println(num1 + " :is min out of 3");
		} else if (num2 < num1 && num2 < num3) {
			System.out.println(num2 + ":is min out of 3");

		} else {
			System.out.println(num3 + ":is min out of 3");

		}
	}

	
//	  public static void findMaxMin(double num1, double num2, double num3) {
//	        double maximum = Math.max(Math.max(num1, num2), num3);
//	        double minimum = Math.min(Math.min(num1, num2), num3);
//	        
//	        System.out.println("Maximum number: " + maximum);
//	        System.out.println("Minimum number: " + minimum);
//	  }
}
