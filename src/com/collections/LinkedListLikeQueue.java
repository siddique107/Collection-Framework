package com.collections;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListLikeQueue {
public static void main(String[] args) {
	LinkedList<String> sports = new LinkedList<String>();
	sports.add("football");
	sports.add("basketball");
	sports.add("chess");
	sports.addFirst("Cricket");
	sports.addLast("Hockey");
	
	sports.removeFirst();
	sports.removeLast();
	sports.removeFirstOccurrence("chess");
	
	Iterator<String> iterator=sports.iterator();
	while(iterator.hasNext())
	{
		System.out.println(iterator.next());
		//sports.add("Kho-Kho"); fail fast
	}
}
}
