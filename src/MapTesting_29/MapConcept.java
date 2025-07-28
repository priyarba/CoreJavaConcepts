package MapTesting_29;

import java.util.HashMap;

public class MapConcept {

	public static void main(String[] args) {
	
		
		//collection:<key, value> pair
		//HashMap(class) --> Map(Interface)
		//Does not maintain the insertion order
		//we can have 1 null key , but cannot have duplicate null keys
		//if you add another null key, it will consider the latest added value.
		//we can have multiple null values
		//Cannot have duplicate keys, but can have duplicate values
		//If the key is null, it will be stored first
		
		HashMap<String, Integer> map =new HashMap<String, Integer>();
		map.put("chrome", 101);
		map.put("firefox", 96);
		map.put("edge", 111);
		
		HashMap <Integer, Integer> map1= new HashMap <Integer, Integer>();
		map1.put(100, 1);
		
		HashMap <String, Object> data= new HashMap <String, Object>();
		data.put("name", "priya");
		data.put("age", 30);
		data.put("destination", "SDET2");
		data.put("isPerm", true);
		data.put("gender", 'f');
		data.put(null, "pune");
		data.put("city", null);
		data.put("number", null);
		data.put(null, null);
		
		
		System.out.println(data.get("name"));
		System.out.println(data.get("destination"));
		System.out.println(data.get("age"));
		//System.out.println(data.get("phone"));//null
		System.out.println(data.get(null));//pune
		
		System.out.println(data);
		
		System.out.println("---------------------------");
		
		//Virtual capacity: 15
		//Each segment is call NODE
		//Every node is divided into 3 parts
		//For every key , java will generate a hashcode and calculate the index
		//Data gets stored based on Index calculation
		//Index or hascode can be duplicate, called as collision
		//In case of duplicate index value, the data will be stored in the linked list of the same index
		//Max linked list capacity is 8 (threshold value)
		//8th onwards: converts linked list to binary tree
		

	}

}
