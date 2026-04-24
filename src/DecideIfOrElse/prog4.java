package DecideIfOrElse;

import java.util.Scanner;

public class prog4 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter your Sallary");
		int sallary = sc.nextInt();

		System.out.println("Please enter your years of service");
		int Years = sc.nextInt();

		if (Years > 5) {
			System.out.println("Your will be given bonus of " + (.05 * sallary));
		} else {
			System.out.println("Not eligible for Bonus");
		}
	}

}
