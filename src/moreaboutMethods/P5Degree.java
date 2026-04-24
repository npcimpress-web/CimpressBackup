package moreaboutMethods;

class P5Degree {

	public static void main(String[] args) {

		P5Degree P5 = new P5Degree();
		undergraduate up = new undergraduate();
		postgraduate pp = new postgraduate();

		P5.getDegree();
		up.getDegree();
		pp.getDegree();

	}

	void getDegree() {
		System.out.println("I got a degree");
	}
}

class undergraduate extends P5Degree {
	void getDegree() {
		System.out.println("I am undergraduate");

	}
}

class postgraduate extends P5Degree {

	void getDegree() {
		System.out.println("I am postgraduate");

	}

}
