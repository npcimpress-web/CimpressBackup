package Ownmethods;

import java.util.Scanner;

public class Prog2 {

	public static void main(String[] args) {
		// Define a program to find out whether a given number is even or odd.

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		int num = sc.nextInt();
		
		isEvenOrOdd(num);		

	}

	public static void isEvenOrOdd(int num) {
		
		if(num%2==0) {
			System.out.println(num+ ":is Even");
		}
		else {
			System.out.println(num+ ":is odd");
		}
		
	}

}
