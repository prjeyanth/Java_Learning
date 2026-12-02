package org.day11.sep30;

public class Company_Instance {
	
	int age =32;
	
	public static void empAge(){
		int age =26;
		System.out.println("Employee age:"+age);
	}
	
	public static void main(String args[]) {
		Company_Instance cmp=new Company_Instance();
		cmp.empAge();
		System.out.println(cmp.age);
		
	}

}
