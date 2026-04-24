package ClassesAndMethods;

public class Studentprg {
	int rollno;
	int phoneno;
	String address;

	public static void main(String[] args) {

		Studentprg std = new Studentprg();

		std.rollno = 1;
		std.phoneno = 1234567890;
		std.address = "OLD mondha";
		
		System.out.println(std.rollno);
		System.out.println(std.phoneno);
		System.out.println(std.address);
		

		Studentprg std1 = new Studentprg();

		std1.rollno = 2;
		std1.phoneno = 1234567891;
		std1.address = "OLD mondha Nanded";
		
		System.out.println(std1.rollno);
		System.out.println(std1.phoneno);
		System.out.println(std1.address);

	}

}
