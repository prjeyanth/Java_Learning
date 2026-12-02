package org.day19.oct13;

public class Company extends Employee{
	
	public Company() {
		super(9025651417l);
		System.out.println("company name is greens");
	}
	
	public Company(int a) {
		this();
		System.out.println("ID :"+a);
	}
	
	public Company(String a) {
		this(2026);
		System.out.println("Location :"+a);
	}
	
	public static void main(String[] args) {
		
		new Company("Coimbatore");	
	}

}
