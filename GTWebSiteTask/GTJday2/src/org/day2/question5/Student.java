package org.day2.question5;

/*QUESTION 5:
-------------
     Project   :CollegeInformation
     Package   :org.college
     Class     :College
     Methods   :collegeName(),collegeCode(),collegeRank()

     Class     :Student
     Methods   :studentName(),studentDept(),studentId()

     Class     :Hostel
     Methods   :HostelName()

     Class     :dept
     Methods   :deptName()

Description:
create above 4 class and call all your class methods into the Student using multilevel inheritance.*/

public class Student extends Hostel{
	
	public void studentName() {
		System.out.println("Student name is Rooban Jeyanth");
	}
	public void studentDept() {
		System.out.println("Student Dept is Software Testing");
	}
	public void studentId() {
		System.out.println("Student Id is 007");
	}
	
}
