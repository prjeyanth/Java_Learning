package org.day3.question8.univ;

/*QUESTION 8:
------------
     Project   :UniversityInformation
     Package   :org.univ
     Class     :University
     Methods   :ug(),pg()

     Class     :College
     Methods   :ug(),pg()

Description:
ug(),pg() is just a templete in University class and You have to override the method ug(),pg() in College class.*/

public class College extends University{
	
	@Override
	public void ug() {
		System.out.println("Under Graduate");
	}
	@Override
	public void pg() {
		System.out.println("Post Graduate");
	}
	
	public static void main(String[] args) {
		College clg=new College();
		clg.ug();
		clg.pg();
	}

}
