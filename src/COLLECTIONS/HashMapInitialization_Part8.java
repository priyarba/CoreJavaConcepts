package COLLECTIONS;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class HashMapInitialization_Part8 {
	
	public static Map<String, Integer> marksMap;
	
	static {
		marksMap = new HashMap<>();
		marksMap.put("A", 100);
		marksMap.put("B", 200);
		marksMap.put("C", 300);
	}

	public static void main(String[] args) {
		
		//1. Using HashMap class
		HashMap<String, String> map1 = new HashMap<>();
		Map<String, String> map2 = new HashMap<>();
		
		//2. Static way: static hashmap:
		System.out.println(HashMapInitialization_Part8.marksMap.get("A"));
		
		//3. Immutable map with only one Single entry
		Map<String, Integer> map3 =Collections.singletonMap("test", 100);
		System.out.println(map3.get("test"));
		//map3.put("abc", 200); //UnsupportedOperationException

		//4. JDK 8:
		//creating 2D array of Strings using stream and collecting in the form map
		Map<String, String> map4 = Stream.of(new String [] [] {
			{"Tom", "A Grade"},
			{"Naveen", "A+ Grade"},
		}).collect(Collectors.toMap(data -> data[0], data -> data[1]));
		
		System.out.println(map4.get("Tom"));
		map4.put("Lisa", "A++ Grade");
		System.out.println(map4.get("Lisa"));
		
		//5. USing SimpleEntry:  Immutable Map:
		Map<String, String> map6 = Stream.of(
				new AbstractMap.SimpleImmutableEntry<>("Naveen", "Java"),
				new AbstractMap.SimpleImmutableEntry<>("Tom", "Python")

				).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		System.out.println(map6.get("Naveen"));
		map6.put("Steve", "Ruby");
		System.out.println(map6.get("Steve"));
		
		//6. JDK 1.9: 
		//emptyMap
		Map<String, String> emptyMap = Map.of();
		//emptyMap.put("Naveen", "Java");
		//System.out.println(emptyMap.get("Naveen")); //UnsupportedOperationException
		
		//singleton Map:
		Map<String, String> singletonMap = Map.of("k1", "v1");
		System.out.println(singletonMap.get("k1"));
		//singletonMap.put("k2", "v2"); //UnsupportedOperationException
		
		//Multiple values map: max 10 pairs can be stored:
		Map<String, String> multiMap =Map.of("k1","v1","k2","v2","k3","v3");
		System.out.println(multiMap.get("k2"));
	
		//ofEntries method: no limitations on pair (key-value)
		//Immutable Maps:
		Map<String, Integer> map7 =Map.ofEntries(
				new AbstractMap.SimpleEntry<>("A",100),
				new AbstractMap.SimpleEntry<>("B", 200),
				new AbstractMap.SimpleEntry<>("C", 300)
				
				);
		System.out.println(map7.get("C")); //300
		//map7.put("D", 400); //UnsupportedOperationException
		
		//maps using Guava: this needs Guava dependency in pom.xml
//		Map<String, String> titleMaps = ImmutableMap.of("Google", "GoogleMaps","Amazon","FlipKart");
//		System.out.println(titleMaps.get("Google"));
	}

}
