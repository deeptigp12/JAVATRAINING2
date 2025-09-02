package com;
import java.util.*;


public class Demo2 {

	public static void main(String[] args) {
		//HashMap map = new HashMap<>();
		//LinkedHashMap map = new LinkedHashMap<>();
		TreeMap map = new TreeMap<>();
		//Hashtable map = new Hashtable();
		map.put("111", "Abi");
		map.put("897", "Ramesh");
		map.put("228", "Suresh");
		map.put("131", "Ravi");
		map.put("DDD", "Barath");
		map.put("AAA", "Naresh");
		
		
		//using entryset
		System.out.println("======USING ENTRY SET=====");
		Set s = map.entrySet();
		Iterator i = s.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		//using keyset
		System.out.println("======USING KEY SET=====");
		Set ks = map.keySet();
		Iterator j = ks.iterator();
		while(j.hasNext()) {
			System.out.println(j.next());
		}
		
		//using values
		System.out.println("======USING VALUES=====");
		Collection v = map.values();
		Iterator k = v.iterator();
		while(k.hasNext()) {
			System.out.println(k.next());
		}
		
		
	}

}
