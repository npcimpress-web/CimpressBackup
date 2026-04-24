package subclass;

public class Maincls {

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(5, 8);
		Square s = new Square(5);

		System.out.println("Rectangle details");
		rectangle.calculateArea();
		rectangle.calculatePerimeter();
		System.out.println("Square details");
		s.calculateArea();
		s.calculatePerimeter();

	}

}
