package day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		// Declaration
		HashSet myset = new HashSet();
//		Set myset = new HashSet();
//		HashSet <String> myset = new HashSet<String>();
		
		// Adding some elements into hashset
		myset.add(100);
		myset.add(10.5);
		myset.add("welcome");
		myset.add(true);
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(null);
		
		// Printing hashset	
		System.out.println(myset);  //[null, A, 100, 10.5, welcome, true]
		
		// Removing element from hashset
		myset.remove(10.5);  // 10.5 is value (not an index)
		System.out.println("After removing: " + myset);  //[null, A, 100, welcome, true]
		
		// Inserting element - not possible because we don't have index
		// Accessing specific element - not possible
		
		// Convert HashSet --> ArrayList
		ArrayList al = new ArrayList(myset); // we can access specific element from HashSet by
		               					    //  converting it into ArrayList.
		
		System.out.println(al);
		System.out.println(al.get(3));
		
		
		//Read all element from HashSet using for..each loop
		for(Object x:myset)
		{
			System.out.println(x);
		}
		
		// Read all element from HashSet using iterator
		Iterator it =myset.iterator();
		
		
		
		
		
		

	}

}
