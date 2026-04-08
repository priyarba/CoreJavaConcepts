package COLLECTIONS;

import java.util.HashMap;
import java.util.Map.Entry;

public class P04_HashMapConcept {

	public static void main(String[] args) {
		
		//Hashmap is a class, implements Map Interface
		//extends AbstractMap
		//It contains only unique elements
		//stores the value in the form of Key-value pair
		//It can have only 1 null key and multiple null values
		//It maintains no insertion order
		//HashMap is non-synchronized - not thread safe
		//Concurrent Modification Exception - Fail-Fast condition:
		//--When more the one requests are modified at the same time it gives the above exception 
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Selenium");
		hm.put(2, "Java");
		hm.put(3, "testing");
		hm.put(4, "QA");
		hm.put(5, "testing");
		
		System.out.println(hm);
		
		System.out.println(hm.get(1)); //selenium
		System.out.println(hm.get(4)); //QA
		
		//print all the values
		for(Entry m : hm.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
		
		//remove
		System.out.println(hm); //{1=Selenium, 2=Java, 3=testing, 4=QA}
		hm.remove(3);
		System.out.println(hm); //{1=Selenium, 2=Java, 4=QA}
		//Insertion order doesn't change after removal
		
		//-------------------------------------------------
		
//		HashMap<Integer, P02_Employee> emp = new HashMap<Integer , P02_Employee>();
//		
//		P02_Employee e1 = new P02_Employee("Tom", 26, "QA");
//		P02_Employee e2 = new P02_Employee("Peter", 27, "Dev");
//		P02_Employee e3 = new P02_Employee("Steve", 28, "Admin");
//		
//		emp.put(1, e1);
//		emp.put(2, e2);
//		emp.put(3, e3);
//		
//		//traverse the hashmap:
//		for(Entry<Integer, P02_Employee> m : emp.entrySet()) {
//			int key = m.getKey();
//			P02_Employee e = m.getValue();
//			System.out.println("Employee "+ key + " info: ");
//			
//			System.out.println(e.name + " "+ e.age + " " + e.dept);
//		}

	}

}
