package org.day7.question10;

import java.util.ArrayList;
import java.util.Arrays;

/*QUESTION 10:
-------------
QUESTION 10.1:
--------------
Description : Create a new ArrayListlists with values and return the common values
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 30,40,50,60,80

QUESTION 10.2:
--------------
Description : Create a new ArrayListlists with values and return the common values
              Input : List = 10,20,30,90,10,10,40,50
              Input : List = 10,20,60,50,40,70,80,90

QUESTION 10.3:
--------------
Description : Create a new ArrayListlists with values and return the common values
              Input : List = 10,20,30,40,50,60,70,80
              Input : List = 100,200,300,400,500,600,700,8000*/

public class ArrayListReturn {

	public static void main(String[] args) {
		
		ArrayList<Integer> li1=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		ArrayList<Integer> li2=new ArrayList<Integer>(Arrays.asList(30,40,50,60,80));
		ArrayList<Integer> c1= new ArrayList<Integer>();
		for(Integer x:li1) {
			if(li2.contains(x)) {
				c1.add(x);
			}
		}
		System.out.println(c1);
		
		ArrayList<Integer> li3=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		ArrayList<Integer> li4=new ArrayList<Integer>(Arrays.asList(10,20,60,50,40,70,80,90));
		ArrayList<Integer> c2= new ArrayList<Integer>();
		for(Integer x:li3) {
			if(li4.contains(x)) {
				c2.add(x);
			}
		}
		System.out.println(c2);
		
		ArrayList<Integer> li5=new ArrayList<Integer>(Arrays.asList(10,20,30,40,50,60,70,80));
		ArrayList<Integer> li6=new ArrayList<Integer>(Arrays.asList(100,200,300,400,500,600,700,8000));
		ArrayList<Integer> c3= new ArrayList<Integer>();
		for(Integer x:li5) {
			if(li6.contains(x)) {
				c3.add(x);
			}
		}
		System.out.println(c3);
	}

}
