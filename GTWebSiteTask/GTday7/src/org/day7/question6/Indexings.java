package org.day7.question6;

import java.util.ArrayList;
import java.util.List;

/*QUESTION 6:
------------
QUESTION 6.1:
--------------
Description : Get the value present at 2nd index
              Input:   List = 10,20,30,40,50,60

QUESTION 6.2:
--------------
Description : Get the value present at 4th index
              Input:   List = 100,200,300,400,500,600,700

QUESTION 6.3:
--------------
Description : Get the value present at 8th index
              Input:   List = 105,205,305,405,505,605,705,805

QUESTION 6.4:
--------------
Description : Get the each value of list by using normal for loop
              Input:   List = 105,205,305,405,505,605,705,805

QUESTION 6.5:
--------------
Description : Get the each value of list by using enhanced for loop
              Input:   List = 105,205,305,405,505,605,705,805
*/

public class Indexings {
	
	public static void main(String[] args) {
		
		System.out.println();
		System.out.println("Question 1:");
		List<Integer> li= new ArrayList<Integer>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		li.add(60);
		System.out.println(li.get(2));
		System.out.println();
		System.out.println("Question 2:");
		List<Integer> li1= new ArrayList<Integer>();
		li1.add(100);
		li1.add(200);
		li1.add(300);
		li1.add(400);
		li1.add(500);
		li1.add(600);
		li1.add(700);
		System.out.println(li1.get(4));
		System.out.println();
		System.out.println("Question 3:");
		List<Integer> li2= new ArrayList<Integer>();
		li2.add(105);
		li2.add(205);
		li2.add(305);
		li2.add(405);
		li2.add(505);
		li2.add(605);
		li2.add(705);
		li2.add(805);
		System.out.println(li2.get(7));
		System.out.println();
		System.out.println("Question 4:");
		List<Integer> li3= new ArrayList<Integer>();
		li3.add(105);
		li3.add(205);
		li3.add(305);
		li3.add(405);
		li3.add(505);
		li3.add(605);
		li3.add(705);
		li3.add(805);
		System.out.println(li3.get(7));
		System.out.println();
		System.out.println("Question 5:");
		List<Integer> li4= new ArrayList<Integer>();
		li4.add(105);
		li4.add(205);
		li4.add(305);
		li4.add(405);
		li4.add(505);
		li4.add(605);
		li4.add(705);
		li4.add(805);
		for(int i=0;i<li4.size();i++) {
			System.out.println(li4.get(i));
		}
		System.out.println();
		System.out.println("Question 6:");
		List<Integer> li5= new ArrayList<Integer>();
		li5.add(105);
		li5.add(205);
		li5.add(305);
		li5.add(405);
		li5.add(505);
		li5.add(605);
		li5.add(705);
		li5.add(805);
		for(int x:li5) {
			System.out.println(x);
		}
	}

}
