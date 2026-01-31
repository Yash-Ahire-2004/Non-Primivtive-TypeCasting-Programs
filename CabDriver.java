package typeCasting;

import java.util.Scanner;

public class CabDriver {
	public static void main(String[] args) {
		Cab c = null;

		System.out.println("**** Welcome to Ola Cabs ****");
		System.out.println();
		System.out.println("1. Mini");
		System.out.println("2. Sedan");
		System.out.println("3. SUV");
		System.out.println("4. Luxury");
		System.out.println("Enter the Choice: ");
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		switch (choice) {
		case 1: {
			c = new Mini();
			System.out.println("Mini is Selected");
		}
			break;
		case 2: {
			c = new Sedan();
			System.out.println("Sedan is Selected");
		}
			break;
		case 3: {
			c = new SUV();
			System.out.println("SUV is Selected");
		}
			break;
		case 4: {
			c = new Luxury();
			System.out.println("Luxury is Selected");
		}
			break;
		default:
			System.out.println("Invalid Choice!!!!");
		}

		if (c instanceof Mini) {
			System.out.println(((Mini) c).price + " per km");
		}
		else if (c instanceof Sedan) {
			System.out.println(((Sedan) c).price + " per km");
		}
		else if (c instanceof SUV) {
			System.out.println(((SUV) c).price + " per km");
		}
		else if (c instanceof Luxury) {
			System.out.println(((Luxury) c).price + " per km");
		}
	}
}