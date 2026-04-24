package arrayOfObjects;

import java.util.Scanner;

//only one class will be public i.e main method
class Student {

	int marks;
	int age;

	public Student(int marks, int age) {

		this.marks = marks;
		this.age = age;
	}

}

public class Test {

	public static void main(String[] args) {
		System.out.println("--");
		Student s[] = new Student[3];

		for (int i = 0; i < s.length; i++) {
			Scanner sc = new Scanner(System.in);
			s[i] = new Student(sc.nextInt(), sc.nextInt());
		}
		int totalMarks = 0;
		int age = Integer.MIN_VALUE;
		for (Student k : s) {

			System.out.println(k.marks + " " + k.age);

			totalMarks = (totalMarks + k.marks);

			if (k.age > age) {

				age = k.age;
			}

		}
		System.out.println(totalMarks / s.length);
		System.out.println(age);

	}

}
