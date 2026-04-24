package charactersandstring;

public class Prog7 {

	public static void main(String[] args) {
		String s = "Rahul Kumar Thakur";// R.K.Thakur
		String str[] = s.split(" ");

		for (int i = 0; i < str.length; i++) {
			if (i == str.length - 1) {
				System.out.println(str[i]);
				break;
			}
//				else {
			System.out.print(str[i].charAt(0) + ".");
//			}

		}
		
		
	}

}
