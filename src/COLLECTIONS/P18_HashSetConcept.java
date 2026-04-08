package COLLECTIONS;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class P18_HashSetConcept {

	public static void main(String[] args) {
		
		//Duplicate values will be overidden
		//Does not maintains insertion order
		//Allows 1 null value. If you add multiple null values, it will be overidden
		// HAsh set used HashMap Internally
		// values are stored in key; 
		// And in place of value a final constant reference Object variable will be stored
		// private static final Object PRESENT = new Object();
		
		Set<String> hs = new HashSet<String>();
		hs.add("Alpha");
		hs.add("testing");
		hs.add("Beta");
		hs.add("Alpha");
		hs.add("Alpha");
		hs.add(null);
		hs.add(null);
		
		System.out.println(hs); //[null, testing, Alpha, Beta]
		
		System.out.println(hs.contains("testing")); //true
		
		//forEach
		System.out.println("************ for each *************");
		
		for(String e : hs) {
			System.out.println(e);
		}
		
		//Iterator
		System.out.println("************* Iterator *******************");
		
		Iterator<String> it = hs.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		hs.remove("Beta");
		System.out.println(hs); // [null, testing, Alpha]
		
		//---------------------------------------------
		
		Set<Integer> first = new HashSet<Integer>();
		first.addAll(Arrays.asList(new Integer[] {1,3,4,6,8,9,10}));
		
		Set<Integer> second = new HashSet<Integer>();
		second.addAll(Arrays.asList(new Integer[] {1,2,3,5,6,7,9}));
		
		//get the union: prints all the values ignoring duplicates
		Set<Integer> union = new HashSet<Integer>(first);
		union.addAll(second);
		System.out.println(union); //[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
		
		//get the intersection: print duplicate values
		Set<Integer> intersection = new HashSet<Integer>(first);
		intersection.retainAll(second);
		System.out.println(intersection);//[1, 3, 6, 9]

		//get the differences: removes duplicate values and prints only unique from 1st array
		Set<Integer> diff = new HashSet<Integer>(first);
		diff.removeAll(second);
		System.out.println(diff);//[4, 8, 10]
	}

}
