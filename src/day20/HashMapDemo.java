package day20;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// Declaration
		HashMap map = new HashMap();
		Map mymap = new HashMap();
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		
		// Adding pairs
		hm.put(101, "John");
		hm.put(102, "Scott");
		hm.put(103, "Marry");
		hm.put(104, "Scott");
		hm.put(102, "David");
		
		System.out.println(hm);  //{101=John, 102=David, 103=Marry, 104=Scott}
		System.out.println("Size of HashMap: " + hm.size());  //Size of HashMap: 4
		
		// Remove pairs
		hm.remove(103);  // 103 is key of the pair
		System.out.println("After removing pair: " + hm);
		
		// Access value of the key
		System.out.println(hm.get(102));  // 102 is key   Output-->David
		
		
		// get all the keys of the hashmap
		System.out.println(hm.keySet());  //[101, 102, 104]
		
		// get all the values of the hashmap
		System.out.println(hm.values());  //[John, David, Scott]
		
		// get keys along with the values
		System.out.println(hm.entrySet());  //[101=John, 102=David, 104=Scott] --> This is Set
		System.out.println(hm);             //{101=John, 102=David, 104=Scott} --> This is List
		
		
		// Reading data from hashmap
		// using for..each loop
		/*for(int k:hm.keySet())
		{
			System.out.println(k + "   " + hm.get(k));
		}*/
		
		
		// Using Iterator
		Iterator <Entry <Integer, String>> it= hm.entrySet().iterator();
		
		while(it.hasNext()){
			{
				Entry<Integer, String> entry = it.next();
				System.out.println(entry.getKey() + "   " + entry.getValue());
			}
		}
		
		
		//clear the hashmap
		hm.clear();
		System.out.println(hm.isEmpty());   // true
		System.out.println(hm);             // {}
		System.out.println(hm.entrySet());  // []
		
		
		
		
		
		
		
		
		
		
		
	}

}
