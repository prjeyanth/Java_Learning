package org.day2.question8;

import java.util.Scanner;

/*QUESTION 8:
------------
Description: Using Scanner class get the below details
             StudentId
             StudentName
             StudentEmail
             StudentPhoneno
             StudentDept
             StudentGender
             StudentCity */

public class Student {
	
	public static void main(String[] args) {
		
		System.out.println("Enter the Student details:");
		Scanner io=new Scanner(System.in);
		System.out.print("Enter the Student Id:");
		int stdId = io.nextInt();
		io.nextLine();
		System.out.print("Enter the Student Email:");
		String stdEmail = io.nextLine();
		System.out.print("Enter the Student Phoneno:");
		
		Long stdPhoneno = io.nextLong();
		System.out.print("Enter the Student Dept:");
		String stdDept = io.next();
		System.out.print("Enter the Student Gender:");
		char stdGen = io.next().charAt(0);
		io.nextLine();
		System.out.print("Enter the Student City:");
		String stdCity =io.nextLine();
		
		
		System.out.println("\n------Student Details");
		System.out.println("Id      :"+stdId);
		System.out.println("Email   :"+stdEmail);
		System.out.println("Phone no:"+stdPhoneno);
		System.out.println("Dept    :"+stdDept);
		System.out.println("Gender  :"+stdGen);
		System.out.println("City    :"+stdCity);
		
		io.close();
		
		
	}

}
