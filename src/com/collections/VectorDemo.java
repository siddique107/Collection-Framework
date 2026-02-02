package com.collections;

import java.util.Iterator;
import java.util.Vector;

public class VectorDemo {
	public static void main(String[] args) {
		Vector<String> vecto =new Vector<>();
		vecto.add("Hello");
		vecto.add("By");
		vecto.add("Good By");
		vecto.add("Good Morning");
		vecto.add("Hello");
		vecto.add(null);
		
		Iterator<String> iterator = vecto.iterator();
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
		}
		
	}

}
