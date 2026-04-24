package ClassesAndMethods;

import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter three sides");

		// System.out.println("\n Enter the Three sides of triangle: ");

		int side1 = sc.nextInt();
		int side2 = sc.nextInt();
		int side3 = sc.nextInt();

		double A = Area(side1, side2, side3);
		System.out.println("Area is: " + A);

		int P = Perimiter(side1, side2, side3);

		System.out.println("Permiter is: " + P);

	}

	private static int Perimiter(int side1, int side2, int side3) {

		int p = side1 + side2 + side3;

		return p;

	}

	public static double Area(int side1, int side2, int side3) {

		double s = (side1 + side2 + side3) / 2;

		System.out.println(s);

		double A = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));

		return A;

	}

}
