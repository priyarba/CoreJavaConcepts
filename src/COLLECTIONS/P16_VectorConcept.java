package COLLECTIONS;

import java.util.Collections;
import java.util.Iterator;
import java.util.Vector;

public class P16_VectorConcept {

	public static void main(String[] args) {
		Vector<Integer> myVector = new Vector<Integer>();
		myVector.add(2);
		myVector.add(4);
		myVector.add(6);
		myVector.add(8);
		myVector.add(10);
		myVector.add(12);
		myVector.add(14);
		myVector.add(16);
		
		System.out.println(myVector); // [2, 4, 6, 8, 10, 12, 14, 16]
		System.out.println(myVector.get(2)); // 6
		
		myVector.remove(3);
		System.out.println(myVector); // [2, 4, 6, 10, 12, 14, 16]
		
		//-------------------------------------------------
		
		Vector<Integer> yourVector = new Vector<Integer>();
		yourVector.add(10);
		yourVector.add(11);
		
		//addAll:
		myVector.addAll(yourVector);
		System.out.println(myVector); //[2, 4, 6, 10, 12, 14, 16, 10, 11]
		
		//remove:
		myVector.removeAll(yourVector);
		System.out.println(myVector); //[2, 4, 6, 12, 14, 16]
		
		//Print all the values:
		//1. Iterator:
		System.out.println("*************Iterator***************");
		
		Iterator<Integer> it = myVector.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//2. for each loop:
		System.out.println("*************For Each Loop***************");
		
		for(Integer i : myVector) {
			System.out.println(i);
		}
		
		//3. For loop:
		System.out.println("*************For Loop***************");

		for(int i=0;i<myVector.size();i++) {
			System.out.println(myVector.get(i));
		}
		
		// Sorting:
		Collections.sort(myVector);
		System.out.println(myVector); //[2, 4, 6, 12, 14, 16]
	}

}
