package org.day8.question7;

import java.util.HashSet;

class Student {
	int stdId;
	String stdName;
	String stdPhone;
	String address;
	String dOB;
	String eMail;
	String gender;
}

public class StudentSet {

	public static void main(String[] args) {
		HashSet<Student> set = new HashSet<Student>();     
		for (int i = 1; i <= 10; i++) {
			Student s = new Student();                     
			s.stdId = i;
			s.stdName = "Student" + i;
			s.stdPhone = "98765432" + i;
			s.address = "Chennai";
			s.dOB = "01-01-2000";
			s.eMail = "student" + i + "@gmail.com";
			s.gender = "Male";
			set.add(s);
		}

		for (Student s : set) {
			System.out.println(s.stdId + " " + s.stdName + " " + s.stdPhone + " " + s.address + " " + s.dOB + " " + s.eMail + " " + s.gender);
		}
	}
}