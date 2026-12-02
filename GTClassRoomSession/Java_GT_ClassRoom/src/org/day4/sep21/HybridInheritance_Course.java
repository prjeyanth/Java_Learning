package org.day4.sep21;

public class HybridInheritance_Course extends HybridInheritance_Institute{

	public void coursename() {
		System.out.println("Course name is Java");
	}
	
	public static void main (String args[]) {
		HybridInheritance_Course crs = new HybridInheritance_Course();
		crs.coursename();
		crs.institutename();
	}
}
