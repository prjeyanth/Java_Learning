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

public class College {
	
	public void collegeDetails() {
		collegeName();
		collegeCode();
		collegeRank();
	}
	public void collegeName() {
		System.out.println("College Name is GreensTechnology");
	}
	public void collegeCode() {
		System.out.println("College Code is TAMB");
	}
	public void collegeRank() {
		System.out.println("College Rank is 1");
	}
	
	public static void main(String[] args) {
		College clg=new College();
		Student std=new Student();
		Hostel hstl=new Hostel();
		Dept dep=new Dept();
		clg.collegeDetails();
		std.studentDetails();
		hstl.hostelName();
		dep.deptName();
	}

}
