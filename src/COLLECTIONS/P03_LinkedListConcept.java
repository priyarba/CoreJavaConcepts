package COLLECTIONS;

import java.util.Iterator;
import java.util.LinkedList;

public class P03_LinkedListConcept {

	public static void main(String[] args) {
		
		LinkedList<String> ll = new LinkedList<String>();
		
		//methods:
		// add()
		// addFirst()
		// addLast()
		// get()
		// set()
		// removeFirst()
		// removeLast()
		// remove(index)
		
		//add():
		ll.add("test");
		ll.add("qtp");
		ll.add("selenium");
		ll.add("RPA");
		ll.add("RFT");

		//print
		System.out.println("Contect of LinkedList: " + ll);
		
		//addFirst():
		ll.addFirst("Shiva");
		
		//addLast():
		ll.addLast("Parvati");
		
		System.out.println("Contect of LinkedList: " + ll);
		
		//get():
		System.out.println(ll.get(0));
		
		//set(): to add a value
		ll.set(0, "Aum");
		System.out.println("Contect of LinkedList: " + ll);
		
		//remove first and last element:
		ll.removeFirst();
		ll.removeLast();
		System.out.println("Contect of LinkedList: " + ll);
		
		//remove by index:
		ll.remove(2);
		System.out.println("Contect of LinkedList: " + ll);
		
		//Interview qstn:
		//How to print all the values of linkedList:
		//1. for loop
		//2. advanced for loop(for each)
		//3. iterator
		//4. while
		
		//1. for loop
		System.out.println("*****Using for loop *******");
		for(int i=0; i<ll.size();i++) {
			System.out.println(ll.get(i));
		}
		
		//2. advanced for loop(for each)
		System.out.println("*****Using advanced for loop *******");
		for(String str:ll) {
			System.out.println(str);
		}
		
		//iterator
		System.out.println("*****Using iterator *******");
		Iterator<String> it =ll.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//while
		System.out.println("*****Using while *******");
		
		int num=0;
		while(ll.size()>num) {
			System.out.println(ll.get(num));
			num++;
		}
	}

}
