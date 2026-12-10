package org.day7.question7;

import java.util.ArrayList;
import java.util.Arrays;

/*QUESTION 7:
------------
QUESTION 7.1:
--------------
Description : Remove the value present at 2nd index
              Input:   List = 10,20,30,40,50,60

QUESTION 7.2:
--------------
Description : Remove the value present at 10th index 
              Input:   List = 10,20,30,90,10,10,40

QUESTION 7.3:
--------------
Description : Remove the last value of 10 present in the list  
              Input:   List = 10,20,30,90,10,10,40
*/

public class Indexingandlisting {
	
	public static void main(String[] args) {
		
		System.out.println();
		ArrayList <Integer> li = new ArrayList<>(Arrays.asList(10,20,30,40,50,60));
		li.remove(1);
		System.out.println(li);
		System.out.println();
		ArrayList<Integer> li2=new ArrayList<>(Arrays.asList(10,20,30,90,10,10,40));
		for(int i=0;i<li2.size();i++) {
			if(i==10) {
				li2.remove(i);
				break;
			}
		}
		System.out.println(li2);
		System.out.println();  
		ArrayList<Integer> li3=new ArrayList<>(Arrays.asList(10,20,30,90,10,10,40));
		li3.remove(li3.lastIndexOf(10));
		System.out.println(li3);
		
	}

}
