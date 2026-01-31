package typeCasting;

public class Developer extends Employee {
	
	public void coding() {
		System.out.println(name + " is writing codes");
	}

	public Developer(String name, int empId, double salary) {
		super(name, empId, salary);
	}
}