package loop;

import java.util.Scanner;

public class Prog7 {
//Take integer inputs from user until he/she presses q ( Ask to press q to quit after every integer input ). 
	//Print average and product of all numbers.

	public static void main(String[] args) {
		String choice = "";
		int sum = 0;
		int product = 1;
		int count = 0;

		
		Scanner input = new Scanner(System.in);
		
		while(!choice.equals("q")) {
		System.out.println("Enter q to quit after every single input");
		choice = input.next();

		if(!choice.equals("q")) {
			int number=Integer.parseInt(choice);
			sum=sum+number;
			product=product*number;
			count++;
		}
	}
		
		System.out.println("Product is: "+product+"\nAverage is: "+((float)sum/count));
	}
}
