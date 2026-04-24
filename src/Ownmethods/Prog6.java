package Ownmethods;

import java.util.Scanner;

public class Prog6 {

	public static void main(String[] args) {
		// Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.
		
		
		Circle();
		
	}

	private static void Circle() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the radius: ");
		int radius = sc.nextInt();

		
		int area= (int) (3.14*radius*radius);
		System.out.println("The area is " + area);
		
		int circumference=(int) (2*3.14*radius);
		System.out.println("The circumference is "+ circumference);
		
	}

}
