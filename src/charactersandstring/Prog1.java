package charactersandstring;

import java.util.Scanner;

public class Prog1 {

	public static void main(String[] args) {
    //Write a program to print a string entered by user.

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your input:");

		String s = sc.next();

		System.out.println("You entered :" + s);
	}

}
