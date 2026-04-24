package subclass;

//Create a class with a method that prints "This is parent class" and its subclass with another 
//method that prints "This is child class".
//Now, create an object for each of the class and call
//1 - method of parent class by object of parent class
//2 - method of child class by object of child class
//3 - method of parent class by object of child class

class ClassCall {

	public static void main(String[] args) {
		// ClassCall cs = new ClassCall();

		ParentClass pc = new ParentClass();
		ChildClass cc = new ChildClass();

		pc.PrintParentClass();
		cc.PrintChildClass();
		cc.PrintParentClass();
	}
}

class ParentClass {

	public void PrintParentClass() {
		System.out.println("This is parent class");
	}
}

class ChildClass extends ParentClass {

	public void PrintChildClass() {
		System.out.println("This is child class");

	}

}
