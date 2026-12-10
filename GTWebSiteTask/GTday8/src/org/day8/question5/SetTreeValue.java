package org.day8.question5;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/*QUESTION 5:
-------------
QUESTION 5.1:
--------------
Description : Create a new HashSet with values and perform removeAll() function
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 30,40,50,60,80

QUESTION 5.2:
--------------
Description : Create a new LinkedHashSet with values and perform removeAll() function
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 10,20,60,50,40,70,80,90

QUESTION 5.3:
--------------
Description : Create a new TreeSet with values and perform removeAll() function
              Input : List = 10,20,30,40,50,60,70,80
              Input : List = 100,200,300,400,500,600,700,8000
*/

public class SetTreeValue {
	
	public static void main(String[] args) {
		 
		HashSet<Integer> hs1=new HashSet<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		HashSet<Integer> hs2=new HashSet<Integer>(Arrays.asList(30,40,50,60,80));
		hs1.removeAll(hs2);
		System.out.println(hs1);
		
		LinkedHashSet<Integer> hs3=new LinkedHashSet<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		LinkedHashSet<Integer> hs4=new LinkedHashSet<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		hs3.removeAll(hs4);
		System.out.println(hs3);
		
		TreeSet<Integer> hs5=new TreeSet<Integer>(Arrays.asList(10,20,30,40,50,60,70,80));
		TreeSet<Integer> hs6=new TreeSet<Integer>(Arrays.asList(100,200,300,400,500,600,700,8000));
		hs5.removeAll(hs6);
		System.out.println(hs5);
		
		
	}

}
