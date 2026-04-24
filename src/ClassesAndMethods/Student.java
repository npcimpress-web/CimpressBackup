package ClassesAndMethods;

 class Student {
	// Create a class named 'Student' with String variable 'name' and integer
	// variable 'roll_no'.
	// Assign the value of roll_no as '2' and that of name as "John" by creating an
	// object of the class Student.

	String name;
	int rollno;


	public static void main(String[] args) {

		Student s = new Student();
		s.name = "Rahul";
		s.rollno = 32;

		System.out.println(s.name);
		System.out.println(s.rollno);

	}
}