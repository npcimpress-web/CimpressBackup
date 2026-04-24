package DecideIfOrElse;

import java.util.Scanner;

public class prog9 {

	public static void main(String[] args) {

		System.out.println("Please enter your input as asked  below");

		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter if you had medical issue ");

//		boolean x = sc.nextBoolean();
//
//		if (x) {
//			System.out.println("Students with Medical issue are allowed to sit");
//		} else {
//			System.out.println("Not allowed to sit");
//		}

		
		String answer=sc.next();
		
		if(answer.equals("Y")) {
			
				System.out.println("Allowed to sit");
			}
			else if(answer.equals("N")) {
				System.out.println("Not allowed");
			}
			
			else {
				System.out.println("Please enter only Y or N");
			}
			
		
	}
}
