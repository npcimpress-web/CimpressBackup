package subclass;

public class Shape1 {

	void p() {

		System.out.println("This is shape");

	}
}

class Rectangle1 extends Shape1 {

	void r() {
		System.out.println("This is rectangular shape");
	}
}

class Circle1 extends Shape1 {
	void c() {
		System.out.println("This is circular shape");
	}

}

class Square1 extends Rectangle1 {
	void S() {
		System.out.println("Square  is rectangle");
	}

}
