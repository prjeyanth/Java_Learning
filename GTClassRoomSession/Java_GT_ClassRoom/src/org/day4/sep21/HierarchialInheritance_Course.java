package org.day4.sep21;

public class HierarchialInheritance_Course extends HierarchialInheritance_Institute{

	public void coursename() {
		System.out.println("Course name is Java");
	}
	
	public static void main (String args[]) {
		HierarchialInheritance_Course crs = new HierarchialInheritance_Course();
		crs.coursename();
		crs.institutename();
	}
}
