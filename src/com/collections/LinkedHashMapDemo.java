package com.collections;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
public static void main(String[] args) {
	LinkedHashMap<Integer,String> li=new LinkedHashMap<Integer, String>();
	li.put(1, "siddique");
	li.put(2, null);
	li.put(null, "sanadi");
	System.out.println(li);
}
}
