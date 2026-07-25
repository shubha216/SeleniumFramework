package CoreJava;

public class s1PR {
	String name;
	int age ;
	Double Salary;
	
	
	s1PR(String n,int a,Double d){
		name = n;
		age = a;
		Salary =d;
		
	
 	}
//	void display() {
//		System.out.println(name);
//		System.out.println(age);
//		System.out.println(Salary);;
//		
//}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public Double getSalary() {
		return Salary;
	}


	public void setSalary(Double salary) {
		Salary = salary;
	}


//	@Override
//	public String toString() {
//		return "s1PR [name=" + name + ", age=" + age + ", Salary=" + Salary + "]";
//	}

}
