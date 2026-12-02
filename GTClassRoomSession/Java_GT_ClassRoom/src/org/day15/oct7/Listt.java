package org.day15.oct7;

import java.util.LinkedList;
import java.util.List;

public class Listt {

	public static void main(String[] args) {

		List li = new LinkedList();
		li.add(1000);
		li.add("java");
		li.add(10000l);
		li.add(10.50f);
		li.add(true);

		System.out.println(li);

		List<Integer> li1 = new LinkedList<Integer>();
		li1.add(10);
		li1.add(11);
		li1.add(12);
		li1.add(13);
		li1.add(14);
		li1.add(15);
		li1.add(25);

		// size
		int size = li1.size();
		System.out.println(size);

		// get

		int get = li1.get(3);
		System.out.println(get);

		// set
//		   li1.set(3, 25);
//		   System.out.println(li1);

		// index of

		int indexOf = li1.indexOf(13);
		System.out.println(indexOf);

		// lastindexof
		int lastIndexOf = li1.lastIndexOf(13);
		System.out.println(lastIndexOf);

		// remove
//		   li1.remove(1);
//		   System.out.println(li1);

		// clear
//		   li1.clear();
//		   System.out.println(li1);

		// contains

		boolean contains = li1.contains(10);
		System.out.println(contains);

		List<Integer> li2 = new LinkedList<Integer>();

		li2.add(10);
		li2.add(11);
		li2.add(12);
		li2.add(13);
		li2.add(14);
		li2.add(15);

		System.out.println(li2);

		// containsall

		boolean containsAll = li2.containsAll(li1);
		System.out.println(containsAll);

		System.out.println("-------looping----");

		for (int i = 0; i < li2.size(); i++) {
			System.out.println(li2.get(i));
		}

		System.out.println();

		for (int x : li2) {
			System.out.println(x);
		}

	}

}