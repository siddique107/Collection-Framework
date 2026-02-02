package com.collections;

import java.util.HashMap;

public class HashMapDemo {
public static void main(String[] args) {
	HashMap<String,Integer> ad= new HashMap<String, Integer>();
	ad.put("Siddique", 23);
	ad.put("sanadi", 23);
	System.out.println(ad);
	  ad.put("sanadi",1724); //duplicate key not maintained
			ad.put(null, 14);
			ad.put("ae", null);
			System.out.println(ad);

}
}
