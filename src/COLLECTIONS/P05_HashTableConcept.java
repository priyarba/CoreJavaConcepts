package COLLECTIONS;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Set;

public class P05_HashTableConcept {

	public static void main(String[] args) {
		
		//It is Similar to Hashmap, but it is sycchronised
		//Stores the values on the basis of Key-value pair
		//Key --> Object--HashCode --> value
		//No null key or null values : NullPointerException
		
		Hashtable h1 = new Hashtable();
		h1.put(1, "Tom");
		h1.put(2, "Jerry");
		h1.put(3, "TV Show");
		
		System.out.println(h1); //{3=TV Show, 2=Jerry, 1=Tom}
		
		//Create a clone copy/ Shallow copy
		Hashtable h2=new Hashtable();
		h2=(Hashtable) h1.clone();
		
		System.out.println(h1); //{3=TV Show, 2=Jerry, 1=Tom}
		System.out.println(h2); //{3=TV Show, 2=Jerry, 1=Tom}
		
		//clear()
		h1.clear();
		
		System.out.println(h1); //{}
		System.out.println(h2); //{3=TV Show, 2=Jerry, 1=Tom}
		
		//contains value:
		Hashtable h3=new Hashtable();
		h3.put("A", "Naveen");
		h3.put("B", "Automation");
		h3.put("C", "Labs");
		
		if(h3.containsValue("Naveen")) {
			System.out.println("Value is found");
		}
		
		//-------------------------------------------------
		
		//Enumeration -- print all the values from Hashtable
		
		Enumeration e =h3.elements();
		
		System.out.println("---Print values from st using enumeration---");
		
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		//---------------------------------------------
		
		//EntrySet(): get all the values from hashtable
		System.out.println("---Print values from using Entry set---");
		Set s = h3.entrySet();
		System.out.println(s);

		//---------------------------------------------
		
		Hashtable h4=new Hashtable();
		h4.put("A", "Naveen");
		h4.put("B", "Automation");
		h4.put("C", "Labs");
		h4.put("C", "Selenium"); //it contains only values
	
		//no null key or null value
		// h4.put("D", null);
		
		System.out.println(h4); // {A=Naveen, C=Selenium, B=Automation}
		
		
		//Check both the tables are equal or not
		if(h3.equals(h4)) {
			System.out.println("both are equal");
		}
		
		//get the value from a key
		System.out.println(h4.get("A"));
		
		//get the hashcode of hashtable object:
		System.out.println(h4.hashCode());
		
		//generics:
		Hashtable<String, String> h5 = new Hashtable<String, String>();
	}

}
