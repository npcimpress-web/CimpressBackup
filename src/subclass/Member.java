package subclass;

public class Member {

	String name;
	int age;
	String phonenum;
	String address;
	double salary;

	public void printSalary() {
		System.out.println(salary);
	}

}

class Employee extends Member {

	String specialization;

}

class Manager extends Member {

	String department;

}
