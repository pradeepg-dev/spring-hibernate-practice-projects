package OOPs;

public class ShallowCopy {
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.name = "pradeep";
		p1.age = 20;

		Person p2 = p1;
		p2.age = 23;
		System.out.println(p2);// pradeep 23
		System.out.println(p1);// pradeep 23

		/*
		 * Assigning Existing object refference to new obj ref is called as ShallowCopy
		 * we can conclude , in shallow copy- if we do any modification on copied object
		 * it will reflect on original object
		 */

	}
}

class Person {
	String name;
	int age;

	public String toString() {
		return this.name + " " + this.age;
	}
}