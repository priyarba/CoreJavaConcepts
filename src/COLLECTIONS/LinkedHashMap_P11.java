package COLLECTIONS;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMap_P11 {

	/* LinkedHashMap Vs HashMap
	 * LinkedHashMap is similar to hashMap; only difference is LinkedHashMap maintains insertion order
	 * Stores the value in a node -- Doubly Linked List
	 * Stores the values in the form of key-value pair
	 * Not synchronized (Not Thread-safe)
	 * Allows 1 null key and multiple null values
	 * Refer LinkedHashMap.PNG
	 */
	
	/* How LinkedHashMap works internally?
	 * Each object will have 16 segments
	 * Each segment is divided into 4 parts
	 * First node of the segment points to the reference of previous segment
	 * 2nd node stores the key
	 * 3rd node stores the value
	 * 4th node stores the reference of next segment
	 * This is called Doubly Linked List
	 * Refer HowLinkedHashMapWorksInternally.PNG
	 * Refer HowLinkedHashMapWorksInternally2.PNG
	 * 
	 * Indexing is done based on the internal calculation of hashcode
	 */
	
	

	public static void main(String[] args) {
		
		Map<String, String> map = new LinkedHashMap<String, String>();
		map.put("A", "Java");
		map.put("B", "Selenium");
		map.put("C", "API");
		
		System.out.println(map); //{A=Java, B=Selenium, C=API}

	}

}
