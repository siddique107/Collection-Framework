package com.collections;

import java.util.HashSet;
import java.util.Iterator;

public class HAshSetDemo {
public static void main(String[] args) {
	HashSet<Integer> it = new HashSet<Integer>();
	it.add(10);
	it.add(20);
	it.add(30);
	System.out.println(it);
	it.add(null);
	it.add(null);
	Iterator<Integer> i=it.iterator();
	while(i.hasNext())
	{
		System.out.println(i.next());
//		it.add(56); fail fast
	}
}
}
