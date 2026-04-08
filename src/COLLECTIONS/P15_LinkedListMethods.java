package COLLECTIONS;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class P15_LinkedListMethods {

	public static void main(String[] args) {
		
		//Linked List is a default class in Java
		//It can be used as List, Stack, Queue
		// It allows null entry
		// it is Dynamic collection
		// Hence insertion and deletion can be easily implemented
		// It can contain duplicate elements
		// It is not synchronized(Not thread safe)
		// In linkedList, manipulation is faster bcoz we dont need any shifting.
		
		//LinkedList constructor:
		
		//LinkedList();
		//LinkedList(Collection c);
		
		LinkedList<String> names = new LinkedList<String>();
		names.add("Tom");
		names.add("Naveen"); 
		names.add("Rob");
		names.add("Peter");
		
		System.out.println(names.size());
		System.out.println(names);
		
		System.out.println(names.get(1));
		
		//Print all the values
		Iterator<String> it = names.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		names.add(4, "Steve");
		System.out.println(names.get(4));
		
		names.add(2, "Ram");
		System.out.println(names.get(2));
		
		//------------------------------------------------
		
		LinkedList<String> users = new LinkedList<String>();
		users.add("peter");
		users.add("Trump");
		
		//addAll
		names.addAll(users);
		System.out.println(names);
		
		//addFirst
		names.addFirst("Kamala");
		System.out.println(names);
		
		//addLast
		names.addLast("Ram");
		System.out.println(names);
		
		//remove
		names.remove(2);
		System.out.println(names); //[Kamala, Tom, Ram, Rob, Peter, Steve, peter, Trump, Ram]
		
		//removeAll
		names.removeAll(users);
		System.out.println(names); //[Kamala, Tom, Ram, Rob, Peter, Steve, Ram]
		
		//removeFirst , removeLast
		names.removeFirst();
		names.removeLast();
		System.out.println(names); //[Tom, Ram, Rob, Peter, Steve]
		
		names.clear();
		System.out.println(names); //[]
		
		//----------------------------------------------
		LinkedList<String> lang = new LinkedList<String>();
		lang.add("Java");
		lang.add("Python");
		lang.add("Selenium");
		lang.add("Ruby");
		
		System.out.println(lang.size());
		
		//reverse the linkedList: Iterator
		Iterator<String> itr = lang.descendingIterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		//forEach Loop:
		for(String e : lang) {
			System.out.println(e);
		}
		
		//sort:
		Collections.sort(lang);
		System.out.println(lang);

	}

}
