package org.day8.question2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/*QUESTION 2:
-----------
QUESTION 2.1:
-------------
Description : Convert the below list in to set(use addAll()) method
              Input : List = 10,20,30,90,10,10,40,50

QUESTION 2.2:
-------------
Description : Convert the below list in to set(use addAll()) method
              Input : List = 105,205,305,405,505,605,705,805,505,605

QUESTION 2.3:
--------------
Description : Convert the below list in to set(use addAll()) method
              Input : List = 100,200,300,400,500,600,700,100,300,500
*/

public class AddallList {
	public static void main(String[] args) {
		
		ArrayList<Integer>li1=new ArrayList<Integer>(Arrays.asList(10,20,30,90,10,10,40,50));
		HashSet<Integer> hs=new HashSet<Integer>();
		hs.addAll(li1);
		System.out.println(li1);
		
		ArrayList<Integer> li2=new ArrayList<Integer>(Arrays.asList(105,205,305,405,505,605,705,805,505,605));
		HashSet<Integer> ls=new HashSet<Integer>();
		ls.addAll(li2);
		System.out.println(li2);
		
		ArrayList<Integer> li3=new ArrayList<Integer>(Arrays.asList(100,200,300,400,500,600,700,100,300,500));
		HashSet<Integer> hls=new HashSet<Integer>();
		hls.addAll(li3);
		System.out.println(li3);
	}
}
