package DecideIfOrElse;

import java.util.Scanner;

public class prog8 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter Number of classes held");

		int x = sc.nextInt();

		System.out.println("Please Number of classes attended");

		int y = sc.nextInt();

		int z = (y*100)/x;
		
		System.out.println("Percentage of class attended "+z);

		if (z < 75) {
			System.out.println("Not allowed to sit in exam");
		} else {
			System.out.println("eligible to sit in exam");
		}

	}
}
