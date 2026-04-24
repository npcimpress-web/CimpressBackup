package Array;

import java.util.Scanner;

public class Prog9 {

	public static void main(String[] args) {
		// Take an array of 10 elements. Split it into middle and store the elements in two dfferent arrays. E.g.-
		//INITIAL array :
		
		System.out.println("Enter Size");
		Scanner sc = new Scanner(System.in);
		//int size = sc.nextInt();
		int arr[] = new int[10];
		int halfSize = arr.length / 2;
        int newArr[] = new int[halfSize];
		for (int i = 0; i < arr.length; i++) {

			System.out.println("Print the value of array[" + i + "]");

			arr[i] = sc.nextInt();

		}
		
		for(int j=0;j<halfSize;j++) {
			
			newArr[j]=arr[j];
		}

		
		
	}
}
