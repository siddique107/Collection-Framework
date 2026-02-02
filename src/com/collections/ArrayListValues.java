package com.collections;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListValues {
public static void main(String[] args) {
	ArrayList<String> li= new ArrayList<String>();
	li.add("siddique");
	li.add("sanadi");
	li.add("sana");
	li.add("Mahamadlatif");
	System.out.println("Array list elements= "+li);
	
	Iterator<String> iterator=li.iterator();
	while(iterator.hasNext())
	{
		System.out.println(iterator.next());
	}
	
	ArrayList<Integer> num= new ArrayList<Integer>();
	num.add(10);
	num.add(20);
	num.add(30);
	System.out.println("Arraylist of Numbers = "+num);
}
}
