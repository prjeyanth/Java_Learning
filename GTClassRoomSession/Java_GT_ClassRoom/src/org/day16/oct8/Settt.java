package org.day16.oct8;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Settt {
	
public static void main(String[] args) {
		
		
		
		System.out.println("-----linkedhashset------insortion order");
		
		
		Set<Integer>set=new LinkedHashSet ();
		set.add(10);
		set.add(11);
		set.add(15);
		set.add(13);
		set.add(14);
		
		System.out.println(set);
		
		System.out.println("-----hashset------Random order");
		
		Set<Integer>set1=new HashSet ();
		set1.add(20);
		set1.add(11);
		set1.add(15);
		set1.add(13);
		set1.add(14);
		
		System.out.println(set1);
		
		
      System.out.println("-----treeset------Assending order");
		
		Set<Integer>set2=new TreeSet ();
		set2.add(20);
		set2.add(11);
		set2.add(15);
		set2.add(13);
		set2.add(14);
		
		System.out.println(set2);
		
		//size
		
		int size = set.size();
		System.out.println(size);
		
		
		//remove
		set.remove(10);
		System.out.println(set);
		
		//clear
		set.clear();
		System.out.println(set);
		
		
		//contains
		boolean contains = set.contains(10);
		System.out.println(contains);
		
		Set<Integer>set3=new LinkedHashSet ();
		set3.add(10);
		set3.add(11);
		set3.add(12);
		set3.add(13);
		set3.add(14);
		
		System.out.println(set3);
		
		//containsall
		
		boolean containsAll = set3.containsAll(set);
        System.out.println(containsAll);
		
		
        System.out.println("----for each loop---");
        
        for(int x:set3) {
        	System.out.println(x);
        }
        
        
        List li2=new LinkedList ();
        li2.addAll(set1);
        System.out.println(li2);
        
        System.out.println(li2.get(2));
        
	    Set li=new LinkedHashSet ();
		li.add(1000);
		li.add("java");
		li.add(10000l);
		li.add(10.50f);
		li.add(true);
		
		System.out.println(li);
		
		System.out.println();
		
		
		for(Object x:li) {
			System.out.println(x);
		}
        
		
	}

}
