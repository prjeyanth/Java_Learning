package org.map;

import java.util.HashMap;
import java.util.Map;

public class LHTMap {
	
	public static void main(String[] args) {
		Map<Integer,String> course=new HashMap<Integer, String>();
		course.put(10, "Java");
		course.put(20, "SQL");
		course.put(30, "OOPS");
		course.put(40, "SQL");
		course.put(50, "Oracle");
		course.put(60, "DB");
		course.put(10, "Selenium");
		course.put(50, "pspl");
		course.put(40, "Hadoop");
		
		System.out.println(course);
		
	}

}
