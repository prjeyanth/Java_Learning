package org.day13.oct5;

public class Control2 {

	public static void main(String[] args) {
//		System.out.println("java");
//		System.out.println("java");
//		System.out.println("java");
//		System.out.println("java");

		System.out.println("------for loop-----");

		// for(value intialze;condition;incre/decre)

		for (int i = 0; i < 4; i++) {
			System.out.println("java");
		}

		System.out.println("---index value----");

		for (int i = 0; i < 5; i++) {
			System.out.println(i);
		}

		System.out.println("----decrement----");

		for (int i = 10; i > 0; i--) {
			System.out.println(i);
		}

		System.out.println("-----nested for loop----");

		for (int i = 0; i < 3; i++) {
			System.out.println("this is comes from i :" + i);
			for (int j = 0; j < 4; j++) {
				System.out.println(j);
			}
		}

		System.out.println("-----while loop-----");

		int a = 0;
		while (a < 4) {
			System.out.println(a);
			a++;
		}

		System.out.println("----do while loop-----");

		int b = 0;
		do {
			System.out.println(b);
			b++;
		} while (b < 4);

		System.out.println("---------jump statments---break---");

		for (int i = 0; i < 4; i++) {
			if (i == 2) {
				break;// stop the loop
			}

			System.out.println(i);

		}

		System.out.println("---------jump statments---continue---");

		for (int i = 0; i < 4; i++) {
			if (i == 2) {
				continue;// skip the loop
			}

			System.out.println(i);

		}

		System.out.println("-------switch statments--------");

		String role = "Hr";

		switch (role) {
		case "Admin":
			System.out.println("Adimn level Access");
			break;
		case "Employee":
			System.out.println("Employee level Access");
			break;
		case "Hr":
			System.out.println("Hr level Access");
			break;
		case "Manager":
			System.out.println("Manger level Access");
			break;
		default:
			System.out.println("no access level");

		}

	}

}
