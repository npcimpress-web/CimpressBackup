package Array;

import java.util.Scanner;

public class Prog5 {
//Write a program to find the sum and product of all elements of an array.

	public static void main(String[] args) {

		int sum = 0;
		int prod = 1;
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];

		for (int i = 0; i < arr.length; i++) {

			System.out.println("Print the value of array[" + i + "]");

			arr[i] = sc.nextInt();

		}

		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			prod = prod * arr[i];

		}
		System.out.println(sum);
		System.out.println(prod);

	}
}
