package charactersandstring;

public class Prog9 {

	public static void main(String[] args) {
//Write a program to delete all consonents from the string "Hello, have a good day".

		String s = "Elephant is big";
		String result = s.replaceAll("[^aeiouAEIOU\\s]", "");

		System.out.println("The original string is " + s);
		System.out.println("The string after removing consonants is " + result);

	}

}
