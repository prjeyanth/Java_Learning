package org.day9.question5;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/*QUESTION 5:
-----------
QUESTION 5.1:
--------------
Description : Create a HashMap with the below key and values and iterate it using enhanced for loop and get the key and values combination.
              key    : 10,20,30,40,50,60,10,50,40
              values : java,sql,oops,Sql,oracle,DB,selenium,psql,Hadoop.

Sample Output:
---------------
10
java
20
sql 
30
oops
40
sql
Description : like this you have to itearte the map

QUESTION 5.2:
--------------
Description : Create a LinkedHashMap with the below key and values and iterate it using enhanced for loop and get the key and values combination..
              key    : 10,20,30,40,50,60,10,50,40
              Values : 10,20,30,40,50,60,10,50,40

QUESTION 5.3:
--------------
Description : Create a TreeHashMap with the below key and values and iterate it using enhanced for loop and get the key and values combination.
              key    : !,@,#,$,%,^,&,*,(,
              Values : 10,20,30,40,50,60,10,50,409

QUESTION 5.4:
--------------
Description : Create a HashTable with the below key and values and iterate it using enhanced for loop and get the key and values combination.
              Key    : vel,Ganesh,Dinesh,Vengat,subash
              Values : Selenium,framework,oracle,corejava,jira*/

public class KeyandValues {
	
	public static void main(String[] args) {
		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		LinkedHashMap<Integer,Integer>lhm=new LinkedHashMap<Integer,Integer>();
		TreeMap<String,Integer>tm=new TreeMap<String,Integer>();
		Hashtable<String,String>ht=new Hashtable<String, String>();
		hm.put(10, "java");hm.put(20, "sql");hm.put(30, "oops");hm.put(40, "Sql");hm.put(50, "oracle");hm.put(60, "DB");hm.put(10, "selenium");hm.put(50, "psql");hm.put(40, "Hadoop");
		lhm.put(10, 10);lhm.put(20, 20);lhm.put(30, 30);lhm.put(40, 40);lhm.put(50, 50);lhm.put(60, 60);lhm.put(10, 10);lhm.put(50, 50);lhm.put(40,40);
		tm.put("!", 10);tm.put("@", 20);tm.put("#", 30);tm.put("$",40);tm.put("%", 50);tm.put("^",60);tm.put("&", 10);tm.put("*",50);tm.put("(", 40);
		ht.put("vel", "Selenium");ht.put("Ganesh", "framework");ht.put("Dinesh", "oracle");ht.put("Vengat", "corejava");ht.put("subash", "jira");

	}

}
