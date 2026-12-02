package org.day10.sep29;


public class GreensBank implements RbiBank, SbiBank {

	// This Program covers both Abstractions and Multiple Inheritance

	@Override
	public void savings() {
		System.out.println("savings 10000");

	}

	@Override
	public void current() {
		System.out.println("current 20000");

	}

	@Override
	public void deposite() {
		System.out.println("deposite 30000");

	}

	@Override
	public void gold() {
		System.out.println("gold 5000");

	}

	public static void main(String[] args) {

		GreensBank bank = new GreensBank();
		bank.savings();
		bank.current();
		bank.deposite();
		bank.gold();

		System.out.println();

		RbiBank bank1 = new GreensBank();
		bank1.savings();
		bank1.current();
		bank1.deposite();

		System.out.println();

		SbiBank bank2 = new GreensBank();
		bank2.savings();
		bank2.current();
		bank2.deposite();
		bank2.gold();

	}

}
