package ClassesAndMethods;

import java.util.Scanner;

public class Area {

	 double length;
	 double breadth;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter length");
		double length = sc.nextDouble();

		System.out.println("Enter breadth");
		double breadth = sc.nextDouble();

		Area rectangle = new Area();

		rectangle.setDim(length, breadth);

		double area = rectangle.getArea();

		System.out.println(area);

	}

	public void setDim(double length, double breadth) {

		this.length = length;
		this.breadth = breadth;

	}

	public double getArea() {

		double Area = length * breadth;

		return Area;
	}

}
