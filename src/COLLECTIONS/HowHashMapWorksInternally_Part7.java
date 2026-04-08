package COLLECTIONS;

public class HowHashMapWorksInternally_Part7 {

	public static void main(String[] args) {
		
		// Default index of HashMap is 0 to 15
		// Its follows key-value pair format
		// Values are stored in nodes and each node is divided into 4 parts 
		//: Key, hashcode of key, value , reference of next node
		// 1 index can have more than 1 linked node; behaving like linkedList. Hashcodes can be dublicate
		
		// When a key is sent in hashmap, a hashcode for the key is generated internally.
		//Based on internal formula, idexing is calculated using the hashcode
		//Similarly it works for get operation as well
		
		//If the key is null, its assigned to index 0 , by default
		
		//equals() method is used to compare the keys 
		//The comparision to find the correct key within the linked-list is a linear operation
		//So, in the worst case scenario the time complexity becomes O(n).
		
		//To adress this issue, java 8 uses Balanced tree, after certain threshold is reached 
		//

	}

}
