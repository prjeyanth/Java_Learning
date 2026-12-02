package org.day7.question5;

import java.util.ArrayList;
import java.util.List;

/*QUESTION 5:
------------
QUESTION 5.1:
--------------
Description : Get the first index value of 10 
              Input:   List = 10,20,30,90

QUESTION 5.2:
--------------
Description : Get the last index value of 10 
              Input:   List = 10,20,30,90,10,10,40,50

QUESTION 5.3:
--------------
Description : Get the index value of 50 
              Input:   List = 10,20,30,90,10,10,40,50

QUESTION 5.4:
--------------
Description : Get the index value of 90 
              Input:   List = 10,20,30,90,10,10,40,50

QUESTION 5.5:
--------------
Description : Get the each index value of 10 present in below list 
              Input:   List = 10,20,30,90,10,10,40,50,10

QUESTION 5.6:
--------------
Description : Get the each index value of 70 present in below list 
              Input:   List = 10,20,30,90,10,10,40,50,10
*/

public class Indexing {

	public static void main(String[] args) {

		System.out.println();
		System.out.println("Question 1 : ");
		List<Integer> li1 = new ArrayList<Integer>();
		li1.add(10);
		li1.add(20);
		li1.add(30);
		li1.add(90);
		System.out.println("Index Value: " + li1.indexOf(10));
		System.out.println();
		System.out.println("Question 2 : ");
		List<Integer> li2 = new ArrayList<Integer>();
		li2.add(10);
		li2.add(20);
		li2.add(30);
		li2.add(90);
		li2.add(10);
		li2.add(10);
		li2.add(40);
		li2.add(50);
		System.out.println("Value: " + li2.lastIndexOf(10));
		System.out.println();
		System.out.println("Question 3 : ");
		List<Integer> li3 = new ArrayList<Integer>();
		li3.add(10);
		li3.add(20);
		li3.add(30);
		li3.add(90);
		li3.add(10);
		li3.add(10);
		li3.add(40);
		li3.add(50);
		System.out.println("Index Value: " + li3.indexOf(50));
		System.out.println();
		System.out.println("Question 4 : ");
		List<Integer> li4 = new ArrayList<Integer>();
		li4.add(10);
		li4.add(20);
		li4.add(30);
		li4.add(90);
		li4.add(10);
		li4.add(10);
		li4.add(40);
		li4.add(50);
		System.out.println("Index Value : " + li4.indexOf(90));
		System.out.println();
		System.out.println("Question 5 : ");
		List<Integer> li5 = new ArrayList<Integer>();
		li5.add(10); // 0
		li5.add(20); // 1
		li5.add(30); // 2
		li5.add(90); // 3
		li5.add(10); // 4
		li5.add(10); // 5
		li5.add(40); // 6
		li5.add(50); // 7
		li5.add(10); // 8
		for (int i = 0; i < li5.size(); i++) {
			if (li5.get(i) == 10) {
				System.out.println(i);
			}
		}
		System.out.println();
		System.out.println("Question 6 : ");
		boolean found =false;
		List<Integer> li6 = new ArrayList<Integer>();
		li6.add(10); // 0
		li6.add(20); // 1
		li6.add(30); // 2
		li6.add(90); // 3
		li6.add(10); // 4
		li6.add(10); // 5
		li6.add(40); // 6
		li6.add(50); // 7
		li6.add(10); // 8

		for (int i = 0; i < li6.size(); i++) {
			if (li6.get(i) == 70) {
				System.out.println("Value 70 is Available");
				found = true;
			}
		}
		if(found==false) {
			System.out.println("Value is not available");
		}

	}
}