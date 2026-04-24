package DecideIfOrElse;

import java.util.Scanner;

public class prog1 {

	public static void main(String[] args) {
		
		System.out.println("Please enter your input");

		Scanner sc=new Scanner(System.in);
		int length=sc.nextInt();
		int breadth=sc.nextInt();
		
		if(length==breadth) {
			System.out.println("Its a square");
		}
		else
			System.out.println("rectangle");
	}

}
