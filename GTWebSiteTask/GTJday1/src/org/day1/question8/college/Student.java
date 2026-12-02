package org.day1.question8.college;

/*QUESTION 8:
------------
     Project   :CollegeInformation
     Package   :org.college
     Class     :College
     Methods   :collegeName(),collegeCode(),collegeRank()

     Class     :Student
     Methods   :studentName(),studentDept(),studentId()

     Class     :Hostel
     Methods   :hostelName()

     Class     :Dept
     Methods   :deptName()

Description:
Create an object for all 4 classes  inside the College class and call all classes methods also follow the all coding standards.*/

public class Student {
	
	public void studentDetails() {
		studentName();
		studentDept();
		studentId();
	}
	
	public void studentName() {
		System.out.println("Rooban Jeyanth P");
	}
	public void studentDept() {
		System.out.println("Java Selenium");
	}
	public void studentId() {
		System.out.println("Student ID is 007");
	}

}
