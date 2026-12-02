package org.day18.oct12;

import java.util.Collection;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Mapppp {
	
public static void main(String[] args) {
		
		System.out.println("----hashtable----random order");
		
		Map<Integer,String>map=new Hashtable<Integer, String>();
		
		map.put(10,"c");
		map.put(20,"c++");
		map.put(70,"java");
		map.put(40,"python");
		map.put(50,"sql");
		
		
		System.out.println(map);
		
		//size
		int size = map.size();
		System.out.println(size);
		
		//get
		String get = map.get(10);
		System.out.println(get);
		
		//rempove
		map.remove(10);
		System.out.println(map);
		
		//clear
		map.clear();
		System.out.println(map);
		
		//containskey
		
		boolean containsKey = map.containsKey(60);
		System.out.println(containsKey);
		
		//containsvalue
		
		boolean containsValue = map.containsValue("java");
		System.out.println(containsValue);
		
		//keyset
		Set<Integer> keySet = map.keySet();
		System.out.println(keySet);
		
		//value
		Collection<String> values = map.values();
		System.out.println(values);
		
		//entryset
		Set<Entry<Integer, String>> entrySet = map.entrySet();
		System.out.println(entrySet);
	
	    for(Entry<Integer, String> x:entrySet) {
	    	System.out.println(x);
	    }
	
	    List li=new LinkedList ();
	    li.addAll(entrySet);
	   
	    System.out.println(li.get(0));
	}

}
