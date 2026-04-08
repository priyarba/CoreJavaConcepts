package PRACTICE;

import java.util.HashMap;
import java.util.Map.Entry;

public class Practice{

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Java");
		hm.put(2, "Selenium");
		hm.put(3, "QTP");
		hm.put(4, "API");
		
		System.out.println(hm);
		
		System.out.println(hm.get(2));
		
		//print all values
		
		for(Entry m : hm.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
		

	}

}
