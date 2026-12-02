package org.day3.question7.edu;

/*QUESTION 7:
------------
     Project   :EducationInformation
     Package   :org.edu
     Class     :Education
     Methods   :ug(),pg()

     Class     :Arts
     Methods   :bSc(),bEd(),bA(),bBA(),ug(),pg()

Description:
You have to override the method ug(),pg() in Arts.*/

public class Arts extends Education{
	
	@Override
	public void ug() {
		System.out.println("Under Graduate");
	}
	@Override
	public void pg() {
		System.out.println("Post Graduate");
	}
	public void bSc() {
		System.out.println("Bachelor of Science");
	}
	public void bEd() {
		System.out.println("Bachelor of Education");
	}
	public void bBA() {
		System.out.println("Bachelor of Administration");
	}
	public void bA() {
		System.out.println("Bachelor of Arts");
	}
	
	public static void main(String[] args) {
		Arts art=new Arts();
		art.ug();
		art.pg();
		art.bBA();
		art.bEd();
		art.bSc();
		art.bA();
	}

}
