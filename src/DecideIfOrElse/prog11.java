package DecideIfOrElse;

import java.util.Scanner;

public class prog11 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked below in char format");

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a character: ");
		String input = sc.next();
		char character = input.charAt(0);

		System.out.println("You entered: " + character);

		if (character >= 'a' && character <= 'z') {
			System.out.println("Entered character" + character + "is lowercase");
		} else if (character >= 'A' && character <= 'Z') {

			System.out.println("Entered character" + character + "is uppercase");

		} else {
			System.out.println("Invalid input");
		}

	}
}
