package COLLECTIONS;

import java.util.Hashtable;

public class P13_HashTableConcept {

	public static void main(String[] args) {
		
		//HASHTABLE
		
		/* Hash table implements Map interface
		 * Hash table is Synchronized (Thread-Safe)
		 * Stores the values in the form of key-value pair
		 * Does not allow null key or null values
		 */
		
		//How HashTable works internally?
		
		/* Initial capacity of HashTable is 11; Load factor is 0.75
		 * LF means, when 75% if storage is utilized, java reloads the capacity of hashtable
		 * In case of put(), java calculates the hashcode for each key.
		 * Index is calculated for the hashcode
		 * Node stores the hashcode, key and value
		 * If index is same for more than one value, the values are stored in the form of linkedList
		 * This is called collision.
		 * 
		 * For get(), index is calculated for the key using its hashcode
		 * .equals is applied to compare the value
		 * 
		 */
		
		Hashtable<String, Integer> hm = new Hashtable<String, Integer>();
		hm.put("Naveen", 100);
		hm.put("Tom", 200);
		hm.put("Lisa", 300);
		hm.put("Peter", 400);
		hm.put("Robby", 500);
		//hm.put("Test", null);
		
		System.out.println(hm.get("Naveen")); //100
		//System.out.println("Test"); //NullPointerException

	}

}
