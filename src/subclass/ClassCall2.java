package subclass;

//Create a class with a method that prints "This is parent class" and its subclass with another 
//method that prints "This is child class".
//Now, create an object for each of the class and call
//1 - method of parent class by object of parent class
//2 - method of child class by object of child class
//3 - method of parent class by object of child class
//In the above example, declare the method of the parent class as private and then repeat the first two operations 
//(You will get error in the third).


class ClassCall2 {

	public static void main(String[] args) {
		// ClassCall cs = new ClassCall();

		PClass pc = new PClass();
		CClass cc = new CClass();

		//pc.PrintParentClass();
		cc.PrintChildClass();
		//cc.PrintParentClass();
	}
}

class PClass {

	private void PrintParentClass() {
		System.out.println("This is parent class");
	}
}

class CClass extends PClass {

	public void PrintChildClass() {
		System.out.println("This is child class");

	}

}
