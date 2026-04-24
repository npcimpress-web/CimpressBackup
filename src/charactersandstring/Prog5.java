package charactersandstring;

public class Prog5 {

	public static void main(String[] args) {
		// Write a program to check if the word 'orange' is present in the "This is
		// orange juice".

		String act = "This is orange juice";

		String exp = "orange";

		if (act.contains(exp)) {
			System.out.println("Present");
		}

		else {
			System.out.println("absent");

		}

	}
}