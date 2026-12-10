package org.day9.question1;

/*QUESTION 1:
QUESTION 1.1:
--------------
Description : Create a HashMap with the below key and values
              key    : 10,20,30,40,50,60,10,50,40
              values : java,sql,oops,Sql,oracle,DB,selenium,psql,Hadoop.

QUESTION 1.2:
--------------
Description : Create a LinkedHashMap with the below key and values
              key    : 10,20,30,40,50,60,10,50,40
              Values : 10,20,30,40,50,60,10,50,40

QUESTION 1.3:
--------------
Description : Create a TreeHashMap with the below key and values
              key    : !,@,#,$,%,^,&,*,(,
              Values : 10,20,30,40,50,60,10,50,40

QUESTION 1.4:
--------------
Description : Create a HashTable with the below key and values
              Key    : vel,Ganesh,Dinesh,Vengat,subash
              Values : Selenium,framework,oracle,corejava,jira
*/

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Mapping {
	
	public static void main(String[] args) {
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		LinkedHashMap<Integer, Integer> lhm= new LinkedHashMap<Integer,Integer>();
		TreeMap<String,Integer> thm=new TreeMap<String,Integer>();
		Hashtable<String,String> ht=new Hashtable<String, String>();
		hm.put(10, "java"); hm.put(20,"sql"); hm.put(30, "oops"); hm.put(40, "Sql"); hm.put(50, "Oracle"); hm.put(60, "DB"); hm.put(10, "Selenium"); hm.put(50, "psql"); hm.put(40, "Hadoop");
		System.out.println(hm);
		System.out.println();
		lhm.put(10, 10);lhm.put(20, 20); lhm.put(30, 30); lhm.put(40, 40);lhm.put(50, 50);lhm.put(60, 60);lhm.put(10, 10);lhm.put(50, 50);lhm.put(40, 40);
		System.out.println(lhm);
		System.out.println();
		thm.put("!", 10);thm.put("@", 20);thm.put("#", 30);thm.put("$", 40);thm.put("%", 50);thm.put("^", 60);thm.put("&", 10);thm.put("*", 50);thm.put("(", 40);
		System.out.println(thm);
		System.out.println();
		ht.put("vel", "Selenium");ht.put("Ganesh", "framework");ht.put("Dinesh", "oracle");ht.put("Vengat", "corejava");ht.put("subash", "jira");
		System.out.println(ht);
	}

}
