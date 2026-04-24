package subclass;

public class Ans {

	public static void main(String[] args) {
		Employee e = new Employee();
		e.name = "RAhul";
		e.age = 30;
		e.phonenum = "8237448844";
		e.address = "Nanded";
		e.salary = 100000;
		e.specialization="CS";
		Manager m = new Manager();
		m.name = "RAhulM";
		m.age = 30;
		m.phonenum = "82348844";
		m.address = "Nanded";
		m.salary = 500000;
		m.department="CSE";
		

		System.out.println("Employee Details:");
        System.out.println("Name: " + e.name);
        System.out.println("Age: " + e.age);
        System.out.println("Phone: " + e.phonenum);
        System.out.println("Address: " + e.address);
        e.printSalary();  // Calling the printSalary method of Member class
        System.out.println("Specialization: " + e.specialization);

        System.out.println("\nManager Details:");
        System.out.println("Name: " + m.name);
        System.out.println("Age: " + m.age);
        System.out.println("Phone: " + m.phonenum);
        System.out.println("Address: " + m.address);
        m.printSalary();  // Calling the printSalary method of Member class
        System.out.println("Department: " + m.department);

	}

}
