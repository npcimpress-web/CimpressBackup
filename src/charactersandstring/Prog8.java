package charactersandstring;

public class Prog8 {

	public static void main(String[] args) {
//Write a program to find the number of vowels, consonents, digits and white space characters in a string.

		String s = "Elephant is big";

		char arr[] = s.toCharArray();

		int vcount = 0;
		int ccount = 0;
		int whitespace = 0;
		int digit = 0;
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u' && arr[i] == 'A'
					|| arr[i] == 'E' || arr[i] == 'I' || arr[i] == 'O' || arr[i] == 'U')

			{
				vcount++;
			}

			else if (Character.isWhitespace(arr[i])) {
				whitespace++;
			}

			else if (Character.isDigit(arr[i])) {
				digit++;
			}

			else {
				ccount++;
			}
			
			

		}
		System.out.println("The number of vowels are " + vcount);
		System.out.println("The number of consonents are " + ccount);
		System.out.println("The number of whitespaces are " + whitespace);
		System.out.println("The number of digits are " + digit);

	}

}
