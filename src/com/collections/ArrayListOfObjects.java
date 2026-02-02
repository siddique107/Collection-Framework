package com.collections;
import java.util.ArrayList;
import java.util.Iterator;

import com.classes.Film;

public class ArrayListOfObjects {
	public static void main(String[] args) {
		Film f1 =new Film("Happy new year",2003,"action,dance","hindi",8.7);
		Film f2 =new Film("Krish",2003,"action,super hero","hindi",8.7);
		ArrayList<Film> films=new ArrayList<>();
		films.add(f1);
		films.add(f2);
		
		System.out.println("Array list size="+films.size());
		for(int i=0;i<films.size();i++)
		{
			System.out.println(films.get(i).getFilmName());
		}
	}

}
  