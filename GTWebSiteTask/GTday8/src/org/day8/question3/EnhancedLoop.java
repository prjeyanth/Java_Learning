package org.day8.question3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/*QUESTION 3:
------------
QUESTION 3.1:
--------------
Description : Get the each value of set by using enhanced  for loop
              Input:   List = 105,205,305,405,505,605,705,805

QUESTION 3.2:
-------------
Description : Create a TreeSet and iterate each value in the set by using enhanced for loop
              Input : List = 10,20,30,40,50,60,70,80,90,10,20


QUESTION 3.3:
-------------
Description : Create a HashSet and iterate each value in the set by using enhanced for loop
              Input : List = 10,20,30,40,50,60,70,80,90,10,20
*/

public class EnhancedLoop {

	public static void main(String[] args) {

		ArrayList<Integer> al1 = new ArrayList<Integer>(Arrays.asList(105, 205, 305, 405, 505, 605, 705, 805));
		Set<Integer> s1 = new HashSet<>();
		for (int x : al1) {
			s1.add(x);
		}
		System.out.println(s1);
		System.out.println();
		ArrayList<Integer> al2 = new ArrayList<Integer>(Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 10, 20));
		Set<Integer> s2 = new TreeSet<>();
		for (int y : al2) {
			s2.add(y);
		}
		System.out.println(s2);
		System.out.println();
		ArrayList<Integer> al3 = new ArrayList<Integer>(Arrays.asList(10,20,30,40,50,60,70,80,90,10,20));
		Set<Integer> s3 = new HashSet<>();
		for (int z : al3) {
			s3.add(z);
		}
		System.out.println(s3);
	}
}
