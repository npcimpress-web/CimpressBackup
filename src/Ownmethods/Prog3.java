package Ownmethods;

import java.util.Scanner;

public class Prog3 {

	public static void main(String[] args) {
		//A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is elligible to vote.


		Scanner sc = new Scanner(System.in);

		System.out.print("Enter your age: ");
		int age = sc.nextInt();

		isEligibleToVote(age);

	}

	public static void isEligibleToVote(int age) {

		if (age >= 18) {
			System.out.println("You are eligible to vote");
		} else {
			System.out.println("You are not eligible to vote");

		}
	}

}
