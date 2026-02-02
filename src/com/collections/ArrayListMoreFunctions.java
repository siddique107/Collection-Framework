package com.collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListMoreFunctions {
public static void main(String[] args) {
	ArrayList <String> players= new ArrayList<>();
	players.add("Siddique");
	players.add("Sanadi");
	players.add("Abrar");
	players.add("Shahid");
	
	System.out.println("Arraylist item= "+players);
	System.out.println("by using size for loop ");
	for(int i=0;i<players.size();i++)
	{
	
		System.out.println(players.get(i));
	}
	System.out.println("By using iterator");
	Iterator<String> iterator=players.iterator();
	while(iterator.hasNext())
	{
		System.out.println(iterator.next());
	}
	
	System.out.println(players.contains("Siddique"));
	players.add(2,"Sana");
	
	System.out.println("by using for loop");
	for(String word:players)
	{
		System.out.println(word);
	}
	players.remove("Sana");
	Collections.sort(players);
	System.out.println(players);
	Collections.reverse(players);
	System.out.println(players);
	
}
}
