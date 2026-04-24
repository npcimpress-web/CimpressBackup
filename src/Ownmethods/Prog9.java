package Ownmethods;

import java.util.Scanner;

public class Prog9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int num = sc.nextInt();

		System.out.println(fact(num));
	}

//	private static void fact(int num) {
//		
//		int fact=1;
//		
//		for(int i=num;i>=1;i--) {
//			
//			fact=fact*i;
//		}
//		System.out.println(fact);
//
//	}
	
	
	public static int fact(int x){
	    if(x == 0 || x == 1){
	      return 1;
	    }
	    else{
	      return fact(x-1)*x;
	    }
	  }

}