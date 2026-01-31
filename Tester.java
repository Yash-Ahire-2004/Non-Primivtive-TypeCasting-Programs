package typeCasting;

public class Tester extends Employee {
	public Tester(String name, int empId, double salary) {
		super(name, empId, salary);
	}

	public void raiseBugs() {
		System.out.println(name + " is raising bugs");
	}
}