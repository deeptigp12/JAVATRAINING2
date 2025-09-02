package com;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.*;

public class Demo1 {

	public static void main(String[] args) {
		
		ArrayList al = new ArrayList(5);
		al.add(100);
		al.add(60);
		al.add(20);
		al.add(40);
		al.add(90);
		System.out.println(al);
		
		System.out.println("=========for loop======");
		for(int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i));
		}
		
		System.out.println("==========iterator=======");
		Iterator i = al.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		Collections.reverse(al);
		System.out.println(al);

	}

}
