package charactersandstring;

import java.util.Scanner;

public class Prog4 {

	public static void main(String[] args) {
		// Write a program to check if the letter 'e' is present in the word 'Umbrella'.

		String s = "Umbrella";

//		if (s.contains("e")) {
//			System.out.println("Contains e");
//		} else {
//			System.out.println("Does not contain e letter");
//		}
		
		
		boolean exists=false;
		
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='e') {
				exists=true;
				break;
			}
		}
		
		System.out.println(exists);
	}

}
