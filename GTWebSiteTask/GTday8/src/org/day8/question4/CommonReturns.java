package org.day8.question4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/*QUESTION 4:
-------------
QUESTION 4.1:
--------------
Description : Create a new HashSet with values and return the common values
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 30,40,50,60,80

QUESTION 4.2:
--------------
Description : Create a new LinkedHashSet with values and return the common values
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 10,20,60,50,40,70,80,90

QUESTION 4.3:
--------------
Description : Create a new TreeSet with values and return the common values
              Input : List = 10,20,30,40,50,60,70,80
              Input : List = 100,200,300,400,500,600,700,8000
*/

public class CommonReturns {
	
	public static void main(String[] args) {
		
		HashSet<Integer> h1 = new HashSet<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		HashSet<Integer> h2 = new HashSet<Integer>(Arrays.asList(30,40,50,60,80));
		h1.retainAll(h2);
		System.out.println(h1);
		
		HashSet<Integer> h3 = new LinkedHashSet<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		HashSet<Integer> h4 = new LinkedHashSet<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		h3.retainAll(h4);
		System.out.println(h3);
		
		TreeSet<Integer> h5 = new TreeSet<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		TreeSet<Integer> h6 = new TreeSet<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		h5.retainAll(h6);
		System.out.println(h5);
		
		
	}

}
