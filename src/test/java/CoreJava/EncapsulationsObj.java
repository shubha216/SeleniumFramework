package CoreJava;

public class EncapsulationsObj {

	public static void main(String[] args) {
		Encapsulations e1 = new Encapsulations();
//		e1.name = "shubhasdf";
//		e1.age = 32;
//		
//		System.out.println(e1.name);
//		System.out.println(e1.age);
		
		e1.SetName("shubham");
        e1.SetAge(31);
		System.out.println(e1.getname());
		System.out.println(e1.getage());

		

	}

}
