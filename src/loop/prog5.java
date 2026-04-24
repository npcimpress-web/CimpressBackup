package loop;

import java.util.Scanner;

public class prog5 {

	public static void main(String[] args) {

		int fact = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number to get its factorial");
		int n=sc.nextInt();
		
		for(int i=n;i>=1;i--)
		{
			fact=fact*i;
			
		}
		System.out.print(fact);
	}

}
