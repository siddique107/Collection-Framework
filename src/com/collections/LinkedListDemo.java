package com.collections;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {
public static void main(String[] args) {
	LinkedList<String> li= new LinkedList<String>();
	li.add("pune");
	li.add("Kolhapur");
	li.add("Mumbai");
	li.add("pune");
	li.add(null);
	
	Iterator<String> iterator=li.iterator();
	while(iterator.hasNext())
	{
		System.out.println(iterator.next());
		//fail fast
			//li.add("pune"); 
		
	}
}
}
