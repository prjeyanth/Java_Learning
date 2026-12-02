package org.day10.sep29;


public class GreensBank_AbstractClass extends RbiBank_AbstractClass{


	public static void main(String[] args) {
		GreensBank_AbstractClass gac=new GreensBank_AbstractClass();
		gac.current();
		gac.deposit();
		gac.savings();
	}

	@Override
	public void savings() {
		System.out.println("Savings 10000");
		
	}

	@Override
	public void current() {
		System.out.println("Current 100000");
		
	}

}
