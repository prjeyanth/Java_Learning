package org.day7.question9;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*QUESTION 9:
-----------
QUESTION 9.1:
-------------
Description : Replace the value 300 into 350 in the list
              Input : List = 100,200,300,400,500,600,700

QUESTION 9.2:
--------------
Description : Replace the value present in 7th index as 90 
              Input:   List = 10,20,30,90,10,10,40,50,10

QUESTION 9.3:
--------------
Description : Replace the 10 into 100 in List
        Input:   List = 10,20,30,90,10,10,40,50,30
        Output:  List = 100,20,30,90,100,100,40,50,30*/

public class Replacing {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> li1=new ArrayList<Integer>(Arrays.asList(100,200,300,400,500,600,700));
		int tmp1 = li1.get(2);
		if(tmp1==300) { li1.set(2, 350);}
		System.out.println(li1);
		System.out.println();
		ArrayList<Integer>li2=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50,10));
		li2.set(7,90);
		System.out.println(li2);
		System.out.println();
		ArrayList<Integer>li3=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50,10));
		Collections.replaceAll(li3, 10, 100);
		System.out.println(li3);
	}

}
