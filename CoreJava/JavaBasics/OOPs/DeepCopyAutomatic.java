package OOPs;

public class DeepCopyAutomatic {
	public static void main(String[] args) throws CloneNotSupportedException {
		Book b1 = new Book();
		b1.name = "java";
		b1.price = 500;

		Book b2 = (Book) b1.clone();
		b2.name = "sql";
		System.out.println(b2);
		System.out.println(b1);
		/*
		 * this is called as Deep copy Here if we change the copied object values ,it
		 * will not effect the original object,bcoz its deep copy
		 */

	}
}

class Book implements Cloneable {
	String name;
	int price;

	public Object clone() throws CloneNotSupportedException {
		return super.clone();

	}

	public String toString() {
		return this.name + "->" + this.price;
	}
}