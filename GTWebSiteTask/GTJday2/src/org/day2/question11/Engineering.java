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

public class Engineering extends Medicine{
	
	public void bE() {
		System.out.println("Bachelor of Engineering");
	}
	public void bTech() {
		System.out.println("Bachelor of Technology");
	}
}
