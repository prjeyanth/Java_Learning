package org.day.question11;

import java.util.ArrayList;
import java.util.Arrays;

/*QUESTION 11:
-------------
QUESTION 11.1:
--------------
Description : Create a new ArrayListlists with values and perform removeAll() function
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 30,40,50,60,80

QUESTION 11.2:
--------------
Description : Create a new ArrayListlists with values and perform removeAll() function
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 10,20,60,50,40,70,80,90

QUESTION 11.3:
--------------
Description : Create a new ArrayListlists with values and perform removeAll() function
              Input : List = 10,20,30,40,50,60,70,80
              Input : List = 100,200,300,400,500,600,700,8000
              */

public class ArrayListRemovall {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> l1=new ArrayList<Integer>(Arrays.asList( 10,20,30,90,10,10,40,50));
		ArrayList<Integer> l2=new ArrayList<Integer>(Arrays.asList(30,40,50,60,80));
		l1.removeAll(l2);
		System.out.println(l1);
		System.out.println();
		ArrayList<Integer> l3=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		ArrayList<Integer> l4=new ArrayList<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		l3.removeAll(l4);
		System.out.println(l3);
		ArrayList<Integer> l5=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		ArrayList<Integer> l6=new ArrayList<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		l5.removeAll(l6);
		System.out.println(l5);
	}

}
