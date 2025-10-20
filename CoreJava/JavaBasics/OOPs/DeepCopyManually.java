package OOPs;

public class DeepCopyManually {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name = "pradeep";
		s1.age = 20;

		Student s2 = new Student();
		s2.name = s1.name;
		s2.age = s1.age;
		s2.age = 23;
		System.out.println(s2);
		System.out.println(s1);

		/*
		 * means we are creating a new object with new keyword and manually copieng the
		 * values from exsisting object...we can canclude in copied object if we change
		 * the valuse it will not effect the original object.
		 * 
		 * Here we have done manually but if its 100 data members it very tough so we
		 * can move clone()&Clonable interface
		 * 
		 */
	}
}

class Student {
	String name;
	int age;

	public String toString() {
		return this.name + " " + this.age;

	}
}