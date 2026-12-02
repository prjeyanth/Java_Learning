package org.day7.question4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/*QUESTION 4:
-------------
QUESTION 4.1:
-------------
Description : Create a new ArrayListlist with values and find the length of it
              Input : List = 10,20,30,90,10,10,40,50

QUESTION 4.2:
-------------
Description : Create a new LinkedListlist with values and find the length of it
              Input : List = 100,200,300,400,500,600,700

QUESTION 4.3:
-------------
Description : Create a new vector with values and find the length of it
              Input : List = 105,205,305,405,505,605,705,805

QUESTION 4.4:
-------------
Description : Create a new LinkedListlist with values and find the size() of it. 
              Input : List = 100,200,300,400,500,600,700
*/

public class ArrayyList {

	public static void main(String[] args) {
		
		System.out.println("Question 1:");
		List <Integer>li= new ArrayList<Integer>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(90);
		li.add(10);
		li.add(10);
		li.add(40);
		li.add(50);
		System.out.println("Array List: "+li);
		System.out.println("Array List Size: "+li.size());
		System.out.println();
		System.out.println("Question 2:");
		List <Integer> li2=new LinkedList<Integer>();
		li2.add(100);
		li2.add(200);
		li2.add(300);
		li2.add(400);
		li2.add(500);
		li2.add(600);
		li2.add(700);
		System.out.println("Array List: "+li2);
		System.out.println("Array List Size: "+li2.size());
		System.out.println();
		System.out.println("Question 3:");
		List <Integer> li3= new Vector<Integer>();
		li3.add(105);
		li3.add(205);
		li3.add(305);
		li3.add(405);
		li3.add(505);
		li3.add(605);
		li3.add(705);
		li3.add(805);
		System.out.println("Array List: "+li3);
		System.out.println("Array List Size: "+li3.size());
		System.out.println();
		System.out.println("Question 4:");
		List<Integer> li4=new LinkedList<Integer>();
		li4.add(100);
		li4.add(200);
		li4.add(300);
		li4.add(400);
		li4.add(500);
		li4.add(600);
		li4.add(700);
		System.out.println("Array List: "+li4);
		System.out.println("Array List Size: "+li4.size());

	}

}
