package moreaboutMethods;

//1.Create a class named 'PrintNumber' to print various numbers of different datatypes by creating different methods 
//with the same name 'printn' having a parameter for each datatype.
class P1 {

	public static void printn(int a) {

		System.out.println(a);

	}

	public static void printn(double b) {

		System.out.println(b);

	}

	public static void printn(String s) {

		System.out.println(s);

	}

	public static void main(String[] args) {
		P1.printn(0);
		P1.printn(1.0);
		P1.printn("Test");
	}
}