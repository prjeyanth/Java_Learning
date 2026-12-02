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

public class Arts extends Engineering{
	
	public void bsc() {
		System.out.println("Bachelor of Science");
	}
	public void bEd() {
		System.out.println("Bachelor of Education");
	}
	public void bA() {
		System.out.println("Bachelor of Arts");
	}
	public void bBA() {
		System.out.println("Bachelor of Business Administrator");
	}

}
