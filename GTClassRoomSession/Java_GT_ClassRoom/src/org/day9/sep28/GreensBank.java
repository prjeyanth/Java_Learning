package org.day9.sep28;

public class GreensBank extends RbiBank {

	@Override
	public void savings() {
		System.out.println("500");
	}

	@Override
	public void current() {
		System.out.println("current minimum balance 300");

	}

	@Override
	public void deposite() {
		System.out.println("deposite 5%");

	}

	public static void main(String[] args) {

		GreensBank bank = new GreensBank();
		bank.savings();
		bank.current();
		bank.deposite();

		System.out.println("----upcasting----");

		RbiBank bank1 = new GreensBank();
		bank1.savings();
		bank1.current();
		bank1.deposite();

	}
}
