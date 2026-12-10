package org.day9.question4;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/*QUESTION 4:
-----------
QUESTION 4.1:
--------------
Description : Create a HashMap with the below key and values and iterate it using enhanced for loop.
              key    : 10,20,30,40,50,60,10,50,40
              values : java,sql,oops,Sql,oracle,DB,selenium,psql,Hadoop.

QUESTION 4.2:
--------------
Description : Create a LinkedHashMap with the below key and values and iterate it using enhanced for loop.
              key    : 10,20,30,40,50,60,10,50,40
              Values : 10,20,30,40,50,60,10,50,40

QUESTION 4.3:
--------------
Description : Create a TreeHashMap with the below key and values and iterate it using enhanced for loop.
              key    : !,@,#,$,%,^,&,*,(,
              Values : 10,20,30,40,50,60,10,50,409

QUESTION 4.4:
--------------
Description : Create a HashTable with the below key and values and iterate it using enhanced for loop.
              Key    : vel,Ganesh,Dinesh,Vengat,subash
              Values : Selenium,framework,oracle,corejava,jira
              */

public class Keyandvalues {

	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		LinkedHashMap<Integer, Integer> lhm = new LinkedHashMap<Integer, Integer>();
		TreeMap<String, Integer> thm = new TreeMap<String, Integer>();
		Hashtable<String, String> ht = new Hashtable<String, String>();
		hm.put(10, "java");
		hm.put(20, "sql");
		hm.put(30, "oops");
		hm.put(40, "Sql");
		hm.put(50, "oracle");
		hm.put(60, "DB");
		hm.put(10, "selenium");
		hm.put(50, "psql");
		hm.put(40, "Hadoop");
		lhm.put(10, 10);
		lhm.put(20, 20);
		lhm.put(30, 30);
		lhm.put(40, 40);
		lhm.put(50, 50);
		lhm.put(60, 60);
		lhm.put(10, 10);
		lhm.put(50, 50);
		lhm.put(40, 40);
		thm.put("!", 10);
		thm.put("@", 20);
		thm.put("#", 30);
		thm.put("$", 40);
		thm.put("%", 50);
		thm.put("^", 60);
		thm.put("&", 10);
		thm.put("*", 50);
		thm.put("(", 40);
		ht.put("vel", "Selenium");
		ht.put("Ganesh", "framework");
		ht.put("Dinesh", "oracle");
		ht.put("Vengat", "corejava");
		ht.put("subash", "jira");
		for(Integer a:hm.keySet()) {
			System.out.println(a);
		}
		for(String b:hm.values()) {
			System.out.println(b);
		}
		for(Integer c:lhm.keySet()) {
			System.out.println(c);
		}
		System.out.println();
		for(Integer d:lhm.values()) {
			System.out.println(d);
		}
		for(String e:thm.keySet()) {
			System.out.println(e);
		}
		for(Integer f:thm.values()) {
			System.out.println(f);
		}
		for(String g:ht.keySet()) {
			System.out.println(g);
		}
		for(String h:ht.values()) {
			System.out.println(h);
		}
	}

}
