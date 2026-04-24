package charactersandstring;

public class Prog6 {

	public static void main(String[] args) {
		// Write a program to find the first and the last occurence of the letter 'o'
		// and character ',' in "Hello, World".

		String str = "Hello, World";
		char target1 = 'o';
		char target2 = ',';

		int firstOccurrence1 = str.indexOf(target1);
		int lastOccurrence1 = str.lastIndexOf(target1);

		int firstOccurrence2 = str.indexOf(target2);
		int lastOccurrence2 = str.lastIndexOf(target2);

		System.out.println("First occurrence of 'o': " + firstOccurrence1);
		System.out.println("Last occurrence of 'o': " + lastOccurrence1);
		System.out.println("First occurrence of ',': " + firstOccurrence2);
		System.out.println("Last occurrence of ',': " + lastOccurrence2);

	}

}
