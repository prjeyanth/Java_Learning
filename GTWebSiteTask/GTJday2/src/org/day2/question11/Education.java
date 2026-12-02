package org.day2.question11;

/*QUESTION 11:
------------
     Project   :EducationInformation
     Package   :org.edu
     Class     :Education
     Methods   :ug(),pg()

     Class     :Arts
     Methods   :bsc(),bEd(),bA(),bBA()

     Class     :Engineering
     Methods   :bE(),bTech()

     Class     :Medicine
     Methods   :physiyo(),dental(),mbbs()

Description:
create above 4 class and call all your class methods into the Education using multilevel inheritance.*/

public class Education extends Arts{
	
	public void ug() {
		System.out.println("Under Graduation");
	}
	public void pg() {
		System.out.println("Post Graduation");
	}
	
	public static void main(String[] args) {
		Education edu = new Education();
		edu.ug();
		edu.pg();
		edu.bsc();
		edu.bEd();
		edu.bA();
		edu.bBA();
		edu.physiyo();
		edu.dental();
		edu.mbbs();
	}
}
