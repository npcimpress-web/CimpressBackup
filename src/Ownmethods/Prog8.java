package Ownmethods;

import java.util.Scanner;

public class Prog8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int marks = sc.nextInt();

		grades(marks);
	}

	private static void grades(int marks) {

		if (marks >= 91 && marks <= 100) {
			System.out.println("Your grade is " + "AA");
		}

		else if (marks >= 81 && marks <= 90) {
			System.out.println("Your grade is " + "AB");
		} else if (marks >= 71 && marks <= 80) {
			System.out.println("Your grade is " + "BB");
		}

		else if (marks >= 61 && marks <= 70) {
			System.out.println("Your grade is " + "BC");
		}

		else if (marks >= 51 && marks <= 60) {
			System.out.println("Your grade is " + "CD");
		}

		else if (marks >= 41 && marks <= 50) {
			System.out.println("Your grade is " + "DD");
		} else {
			System.out.println("Failed");
		}

	}

}