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

public class Hostel extends Dept{
	
	public void hostelName() {
		System.out.println("Hostel Name is Tambaram");
	}

}
