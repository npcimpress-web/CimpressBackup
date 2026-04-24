package ClassesAndMethods;

import java.util.Scanner;

public class Triangle2 {

	int side1;
	int side2;
	int side3;

	Triangle2(int side1, int side2, int side3) {

		// this(); //this():- constructor chaining call
		// instance local
		this.side1 = side1; // ClassesAndMethods.Triangle2@4d41cee
		this.side2 = side2;
		this.side3 = side3;

	}

	private void Peremiter() {

		int p = side1 + side2 + side3;
		System.out.println(p);

	}

	private void Area() {
		double s = (side1 + side2 + side3) / 2;

		// System.out.println(s);

		double A = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));

		System.out.println(A);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter three sides");

		int side1 = sc.nextInt();

		int side2 = sc.nextInt();
		int side3 = sc.nextInt();

		Triangle2 t = new Triangle2(side1, side2, side3);

		t.Area();
		t.Peremiter();

	}

}
