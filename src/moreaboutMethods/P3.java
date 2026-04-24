package moreaboutMethods;

public class P3 {

	public static void area(int side) {

		System.out.println("The area of square is " + Math.pow(side, side));

	}

	public static void area(int length, int breadth) {
		System.out.println("The area of rectangle is " + length * breadth);
	}

	public static void main(String[] args) {

		P3.area(2);
		P3.area(2, 4);

	}

}
