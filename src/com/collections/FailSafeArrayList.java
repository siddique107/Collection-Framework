package com.collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public class FailSafeArrayList {
	public static void main(String[] args) {
		CopyOnWriteArrayList<String> lst=new CopyOnWriteArrayList<>();
		lst.add("Dyp");
		lst.add("SHarad");
		lst.add("Kit");
		lst.add("Rit");
		
		Iterator<String> iterator=lst.iterator();
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
			if(!lst.contains("Bharti vidyapith"))
			 lst.add("Bharti vidyapith");
		}
		System.out.println(lst);
	}

}
 