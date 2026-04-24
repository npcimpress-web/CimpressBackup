package moreaboutMethods;

public class P2 {

	public static void m(int n, char c) {
		System.out.println("The values are :" + n +  "&"  + c);

	}

	public static void m(char c, int n) {
		System.out.println("The values are :" + c +  "&"  + n);

	}

	public static void main(String[] args) {

		P2.m(0, 't');
		P2.m('t', 0);

	}

}
