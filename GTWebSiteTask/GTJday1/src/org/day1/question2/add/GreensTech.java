package org.day1.question2.add;

/* QUESTION 2: 
-------------
     Project   :GreensAddress
     Package   :org.add
     Class     :GreensTech
     Methods   :greensOmr(),greensAdayar(),greensTambaram(),greensVelacherry(),greensAnnaNagar()

Description:
Create an object for GreensTech class and call above methods also follow the all coding standards. */

public class GreensTech {
	
	public void greensOmr() {
		System.out.println("Greens Tech in OMR");
	}
	public void greensAdayar() {
		System.out.println("Greens Tech in Adayar");
	}
	public void greensTambaram() {
		System.out.println("Greens Tech in Tambaram");
	}
	public void greensVelacherry() {
		System.out.println("Greens Tech in Velacherry");
	}
	public void greensAnnaNagar() {
		System.out.println("Greens Tech in Anna Nagar");
	}
	

	public static void main(String[] args) {
		
		GreensTech gt=new GreensTech();
		gt.greensOmr();
		gt.greensAdayar();
		gt.greensTambaram();
		gt.greensVelacherry();
		gt.greensAnnaNagar();
	}

}
