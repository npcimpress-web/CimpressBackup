package arrayOfObjects;

//Write a program to print the name, salary and date of joining of 10 employees in a company.
//Use array of objects.

class Employee {

	String name;
	double salary;
	String dateOfJoining;

	public Employee(String name, double salary, String dateOfJoining) {
		this.name = name;
		this.salary = salary;
		this.dateOfJoining = dateOfJoining;

	}
}

public class EmployeeArrayExample {

	public static void main(String[] args) {

		Employee[] employees = new Employee[10];

//        List<Employee> employees = new ArrayList<>();
//
//        employees.add(new Employee("John Doe", 50000, "2022-01-01"));
//        employees.add(new Employee("Jane Smith", 60000, "2022-02-15"));
//        employees.add(new Employee("Bob Johnson", 55000, "2022-03-10"));
//        employees.add(new Employee("Alice Brown", 70000, "2022-04-05"));
//        employees.add(new Employee("Charlie White", 65000, "2022-05-20"));
//        employees.add(new Employee("Eva Davis", 75000, "2022-06-15"));
//        employees.add(new Employee("Frank Miller", 80000, "2022-07-01"));
//        employees.add(new Employee("Grace Wilson", 90000, "2022-08-10"));
//        employees.add(new Employee("David Lee", 85000, "2022-09-25"));
//        employees.add(new Employee("Helen Turner", 95000, "2022-10-15"));

		employees[0] = new Employee("John Doe", 50000, "2022-01-01");
		employees[1] = new Employee("Jane Smith", 60000, "2022-02-15");
		employees[2] = new Employee("Bob Johnson", 55000, "2022-03-10");
		employees[3] = new Employee("Alice Brown", 70000, "2022-04-05");
		employees[4] = new Employee("Charlie White", 65000, "2022-05-20");
		employees[5] = new Employee("Eva Davis", 75000, "2022-06-15");
		employees[6] = new Employee("Frank Miller", 80000, "2022-07-01");
		employees[7] = new Employee("Grace Wilson", 90000, "2022-08-10");
		employees[8] = new Employee("David Lee", 85000, "2022-09-25");
		employees[9] = new Employee("Helen Turner", 95000, "2022-10-15");

		// Printing details of each employee
		for (Employee employee : employees) {
			System.out.println("Name: " + employee.name);
			System.out.println("Salary: " + employee.salary);
			System.out.println("Date of Joining: " + employee.dateOfJoining);
			System.out.println();

		}
	}
}
