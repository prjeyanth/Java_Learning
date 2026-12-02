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

public class College extends Student{
	
	public void collegeName() {
		System.out.println("College Name is Greens Technology");
	}
	
	public void collegeCode() {
		System.out.println("College code is TAMB");
	}
	
	public void collegeRank() {
		System.out.println("College Rank is 1");
	}
	
	public static void main(String[] args) {
		
		College clg=new College();
		clg.collegeName();
		clg.collegeCode();
		clg.collegeRank();
		clg.studentName();
		clg.studentDept();
		clg.studentId();
		clg.hostelName();
		clg.deptName();
		
	}
}
