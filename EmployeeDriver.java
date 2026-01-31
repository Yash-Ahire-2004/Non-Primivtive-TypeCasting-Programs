package typeCasting;

public class EmployeeDriver {
	public static void main(String[] args) {
		Developer d = new Developer("Yash", 21, 50000.0);
		System.out.println(d.name);
		d.coding();
		
		Employee e1 = d;
		System.out.println(e1.name);
		
		Employee e2 = new Tester("Nilesh", 25, 40000.0);
		System.out.println(e2.name);
	}
}