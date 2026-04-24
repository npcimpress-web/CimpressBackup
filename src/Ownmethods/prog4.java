package Ownmethods;

import java.util.Scanner;

public class prog4 {

	public static void main(String[] args) {
		// Write a program to print the sum of two numbers entered by user by defining
		// your own method.

		Sum();
	}

	private static void Sum() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		double num1 = sc.nextDouble();
        System.out.print("Enter the second number: ");
		
		double num2 = sc.nextDouble();
		
		double num3 = num1 + num2;
		System.out.println("sum is: " + num3);
		// return num3;

	}

}
