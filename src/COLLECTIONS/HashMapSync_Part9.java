package COLLECTIONS;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapSync_Part9 {

	public static void main(String[] args) {
		
		//1. HASHMAP
		// HashMap is not synchronized ; Not thread-safe
		// Can have one null key and multiple null values
		// Does not maintain insertion order
		
		//2. HASHTABLE
		// HashTable are synchronised ; Thread-Safe
		// Slow performance
		// Null key and null values are not allowed
		// Performs a lock mechanism on the object ; while thread 1 is in progress, thread 2 is waiting
		
		//3. SYNCHRONIZED MAP
		// Thread-safe
		// Slow performance
		// Allows 1 null key and multiple null Values
		
		//4. CONCURRENT HASH MAP
		// Thread-safe
		// Fast-performance
		// Null key and null values are not allowed
		// Object is further divided into 16segments ; 1 thread is applied to 1 segement (write operation)
		//Segment level locks will be applied
		// Multiple reading threads is allowed
		//-----------------------------------------------------------------------
		
		//synchronizedMap method in Collections class
		
		Map<String, String> map1 = new HashMap<String, String>();
		map1.put("A", "Java");
		map1.put("B", "Selemium");
		map1.put("C", "SDET");
		
		Map<String, String> syncMap=Collections.synchronizedMap(map1);
		System.out.println(syncMap); // {A=Java, B=Selemium, C=SDET}
		
		//-------------------------------------------------------------------
		
		//ConcurrentHashMap: it does not throw any ConcurrentModificationException
		
		ConcurrentHashMap<String, String> concMap = new ConcurrentHashMap<String, String>();
		concMap.put("1", "Tom");
		concMap.put("2", "Naveen");
		concMap.put("3", "Steve");
		
		System.out.println(concMap); // {1=Tom, 2=Naveen, 3=Steve}
		System.out.println(concMap.get("1")); //Tom
		

	}

}
