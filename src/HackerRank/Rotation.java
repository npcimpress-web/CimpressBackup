package HackerRank;

import java.util.Scanner;

public class Rotation {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your input");
		String s = sc.next();

		if (s.length() % 2 != 0) {
			return;
		}

		String firstHalf = s.substring(0, s.length() / 2);

		String secondhalf = s.substring(s.length() / 2);
		System.out.println(firstHalf);
		System.out.println(secondhalf);

		String str = firstHalf + firstHalf;

		if (str.contains(secondhalf)) {
			System.out.println("1");
		} else {
			System.out.println("0");

		}

//		if (firstHalf.equals(secondhalf)) {
//			System.out.println("1");
//		} else {
//			System.out.println("0");
//
//		}

	}

}
