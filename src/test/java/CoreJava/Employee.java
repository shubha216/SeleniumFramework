package CoreJava;

public class Employee {
	private int age;

	public void setAge(int age) {
		if (age >= 18) {
			this.age = age;
			System.out.println("age must be 18 below");

		} else {
			System.out.println("Age must be 18 or above.");
		}
	}

	public int getage() {
		return age;
	}

}
