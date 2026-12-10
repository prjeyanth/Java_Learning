package org.day7.question8;

import java.util.ArrayList;
import java.util.Arrays;

/*QUESTION 8:
-------------
QUESTION 8.1:
-------------
Description : Add a value 50 in the 2nd index and display the list after adding.
              Input : List = 10,20,30,90,10,10,40,50

QUESTION 8.2:
-------------
Description : Add a value 70 at the end of the list
              Input : List = 10,20,30,90,10,10,40,50

QUESTION 8.3:
-------------
Description : Add a value 80 at the 8th index of list
              Input : List = 10,20,30,90,10,10,40,50

QUESTION 8.4:
-------------
Description : Add a value 100 at the last index of 10 in the list
              Input : List = 10,20,30,90,10,10,40,50
*/

public class ValueAdd {
	
	public static void main(String[] args) {
		
		System.out.println();
		ArrayList<Integer> li1=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		li1.add(2, 50);
		System.out.println(li1);
		System.out.println();
		ArrayList<Integer>li2=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		li2.addLast(70);
		System.out.println(li2);
		System.out.println();
		ArrayList<Integer>li3=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		li3.add(8,80);
		System.out.println(li3);
		System.out.println();
		ArrayList<Integer>li4=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		int tmp = li4.lastIndexOf(10);
		if(tmp!=-1) {
			li4.add(tmp, 100);
		}
		System.out.println(li4);
	}

}
