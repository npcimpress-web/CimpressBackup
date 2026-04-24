package subclass;

public class Rectangle {

	double length;
	double breadth;

	Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;

	}

	public void calculateArea() {
		double area = length * breadth;
		System.out.println("Area of Rectangle: " + area);
	}

	// Method to calculate and print the perimeter of the rectangle
	public void calculatePerimeter() {
		double perimeter = 2 * (length + breadth);
		System.out.println("Perimeter of Rectangle: " + perimeter);
	}
}

class Square extends Rectangle {

	public Square(double side) {
		super(side, side);

	}

}
