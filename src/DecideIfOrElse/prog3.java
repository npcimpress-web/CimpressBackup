package DecideIfOrElse;

import java.util.Scanner;

public class prog3 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter quantity");

		int a = sc.nextInt();

		int totalcost;
		if ((a*100) > 1000) {
			//System.out.println("You will ger discount of 10%"+ (.1*a*100)+"Your total cost is"+ ((a*100)-(.1*(a*100))));
			System.out.println("You will get a discount of 10%: " + (0.1 * a * 100) + ". Your total cost is: " + ((a * 100) - (0.1 * a * 100)));


		} else {
			System.out.println("No discount");

		}

	}

}
