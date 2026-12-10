package org.day8.question1;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/*QUESTIONS:
-----------
QUESTION 1.1:
------------
Description : Create a HashSet for the below values
              Input : List = 10,20,30,40,50,60,70,80,90,10,20

QUESTION 1.2:
------------
Description : Create a LinkedHashSet for the below values
              Input : List = 10,20,30,40,50,60,70,80,90,10,20

QUESTION 1.3:
------------
Description : Create a TreeSet for the below values
              Input : List = 10,20,30,40,50,60,70,80,90,10,20*/

public class CreateHashList {
	
	public static void main(String[] args) {
		
		HashSet<Integer> hs=new HashSet<Integer>(Arrays.asList(10,20,30,40,50,60,70,80,90,10,20));
		System.out.println(hs);
		
		LinkedHashSet<Integer>ls=new LinkedHashSet<Integer>(Arrays.asList(10,20,30,40,50,60,70,80,90,10,20));
		System.out.println(ls);
		
		TreeSet<Integer>ts=new TreeSet<Integer>(Arrays.asList(10,20,30,40,50,60,70,80,90,10,20));
		System.out.println(ts);
	}

}
