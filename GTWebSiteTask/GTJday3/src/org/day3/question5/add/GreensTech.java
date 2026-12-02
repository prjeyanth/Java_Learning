package org.day3.question5.add;

/*QUESTION 5:
-----------
     Project   :GreensAddress
     Package   :org.add
     Class     :GreensTech
     Methods   :greensOmr()

Description
You have to overload the method greensOmr() based on order,type,number. */

public class GreensTech {
	
	//Order
	public void greensOmr() {
		System.out.println("Greens Technology : OMR");
	}
	//Order
	public void greensOmr(String location) {
		System.out.println("Location : "+location);
	}
	//Type
	public void greensOmr(String location, int phoneno) {
		System.out.println("Location : "+location+"\n"+"Phone number : "+phoneno);
	}
	//number
	public void greensOmr(int phoneno, String location) {
		System.out.println("Phone Number : "+phoneno+"\n"+"Location : "+location);
	}
	public static void main(String[] args) {
		GreensTech gt=new GreensTech();
		gt.greensOmr();
		gt.greensOmr("Kandanchavadi");
		gt.greensOmr(22418000, "MGR Salai");
		gt.greensOmr("MGR Salai", 22429000);
	}
}
