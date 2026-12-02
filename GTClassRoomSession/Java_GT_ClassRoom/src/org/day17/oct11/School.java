package org.day17.oct11;

public class School extends Students{

	static School s;
	
	private void roobanset() {
		s.setStdId(7000);
		s.setName("Rooban Jeyanth");
		s.setTamil(50);
		s.setEnglish(50);
		s.setMaths(60);
		s.setScience(60);
		s.setSocialscience(60);
	}
	private void roobanget() {
		System.out.println("--- Student Details ---");
		System.out.println("Id: "+getStdId());
		System.out.println("Name: "+getName());
		System.out.println("Tamil: "+getTamil());
		System.out.println("English: "+getEnglish());
		System.out.println("Maths: "+getMaths());
		System.out.println("Science: "+getScience());
		System.out.println("Social Science: "+getSocialscience());
	}
	private void pumaset() {
		s.setStdId(7001);
		s.setName("Puma");
		s.setTamil(75);
		s.setEnglish(78);
		s.setMaths(96);
		s.setScience(98);
		s.setSocialscience(50);
	}
	private void pumaget() {
		System.out.println("--- Student Details ---");
		System.out.println("Id: "+getStdId());
		System.out.println("Name: "+getName());
		System.out.println("Tamil: "+getTamil());
		System.out.println("English: "+getEnglish());
		System.out.println("Maths: "+getMaths());
		System.out.println("Science: "+getScience());
		System.out.println("Social Science: "+getSocialscience());
	}
	public static void main(String[] args) {
	
		s=new School();
		s.roobanget();
		System.out.println();
		s.pumaset();
	}
}
