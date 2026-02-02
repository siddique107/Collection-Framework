package com.collections;

import java.util.ArrayDeque;
import java.util.Iterator;

public class ArrayDequeDemo {
public static void main(String[] args) {
	ArrayDeque<String> ad =new ArrayDeque<String>();
	ad.add("pune");
	ad.addFirst("Mumbai"); 
    System.out.println(ad);
    ad.removeFirst();
    System.out.println(ad);
    ad.add("delhi");
    ad.addLast("kabnur");
    ad.add("nashik");
    System.out.println(ad);
    Iterator<String> it=ad.iterator();
    while(it.hasNext())
    {
    	System.out.println(it.next());
    	if(!ad.contains("belgam"))
    		ad.addLast("belgam");
    }
 System.out.println(ad);

}
}
