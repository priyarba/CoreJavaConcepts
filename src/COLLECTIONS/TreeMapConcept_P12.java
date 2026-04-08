package COLLECTIONS;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapConcept_P12 {

	public static void main(String[] args) {

		//TreeMap is used when we want to achieve sorting
		
		TreeMap<Integer, String> map = new TreeMap<Integer, String>();

		map.put(1000, "Tom");
		map.put(2000, "Peter");
		map.put(3000, "Steve");
		map.put(11000, "Naveen");
		map.put(1400, "Robby");

		System.out.println(map); // {1000=Tom, 1400=Robby, 2000=Peter, 3000=Steve, 11000=Naveen}
		// prints in sorted order

		map.forEach((k, v) -> System.out.println("key = " + k + " value =  " + v));

		// lastKey
		System.out.println(map.lastKey());// 11000

		// firstKey
		System.out.println(map.firstKey()); // 1000

		// headMap
		Set<Integer> keysLessThan3k = map.headMap(3000).keySet();
		System.out.println(keysLessThan3k); // [1000, 1400, 2000]

		// tailMap
		Set<Integer> keysgrtthan3k = map.tailMap(3000).keySet();
		System.out.println(keysgrtthan3k); // [3000, 11000]

		// ----------------------------------------------------------

		TreeMap<String, Integer> userMap = new TreeMap<String, Integer>();

		userMap.put("James", 100);
		userMap.put("Brad", 200);
		userMap.put("Albert", 400);
		userMap.put("George", 50);
		userMap.put("Larry", 900);
		userMap.put("Ted", 120);
		userMap.put("Paul", 300);

		userMap.forEach((k, v) -> System.out.println("k = " + k + " v = " + v));

		// ------------------------------------------------

		// To print in reverse order

		TreeMap<String, Integer> userMap2 = new TreeMap<String, Integer>(Comparator.reverseOrder());

		userMap2.put("James", 100);
		userMap2.put("Brad", 200);
		userMap2.put("Albert", 400);
		userMap2.put("George", 50);
		userMap2.put("Larry", 900);
		userMap2.put("Ted", 120);
		userMap2.put("Paul", 300);
		
		userMap2.forEach((k, v) -> System.out.println("k = " + k + " v = " + v));

	}

}
