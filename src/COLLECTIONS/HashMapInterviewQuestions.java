package COLLECTIONS;

public class HashMapInterviewQuestions {

	public static void main(String[] args) {
		/* 1. How does put() method of hashMap works?
		 *  On Hashing principle
		 *  Values are stored in the form of key value pair
		 *  Hashcode is calculated for the key and the index is assigned
		 *  
		 * 2. What is the requirment for an object to be used as key or value in Hashmap?
		 *  Hashcode is applied to put() method and index is assigned
		 *  .equals() is applied at the time of get() method
		 *  Both key and value should implement hashcode() and .equals method.
		 *  
		 *  3. What will happen if yoy try to store a key which is already present in Hashmap?
		 *  It overwrites the old value with the new value.
		 *   
		 *  4. Can you store a null key in Java HashMap?
		 *  Yes, 1 null key and multiple null values is allowed
		 *   
		 *  5. Can you store a null value in Java HashMap?
		 *  Yes, 1 null key and multiple null values is allowed
		 *   
		 *  6. How does Hashmap handle collision in java?
		 *  When multiple keys are assigned same index, it creates a new node for the same index
		 *   forming a linked list. This is called collision.
		 *   
		 *  7. Which Data structure hashmap represents?
		 *  Its an implementation of HashTable and it implements LinkedList at the time of collision.
		 *  When the linked list reached the max threshold (8), then linked list is converted to binary tree
		 *  In Binary tree, all smaller values will stored on LHS and higher values from the root value will be stored on RHS
		 *  Time complexity of binary tree is O(log n) , better than linked list(o(n))
		 *  
		 *  8. Can you store a duplicate key in HashMap?
		 *  No, it overrides with the latest key 
		 *  
		 *  9. Can you store a duplicate Value in HashMap?
		 *  Yes, duplicate values are allowed
		 *  
		 *  10. Is HashMap thread-safe in Java?
		 *  No, its synchronized. 
		 *  To make it synchronized, use synchronizedMap or concurrentHashMap
		 *  
		 *  11. What will happen if you use HashMap in multi-threaded Java application?
		 *  Since its not thread-safe, chances are the values of other threads might get modified and corrupted.
		 *  It can destroy the entire data structure
		 *  
		 *  12. Different ways to iterate HashMap?
		 *  Using keySet and iterator
		 *  using entrySet and iterator
		 *  using entrySet and enhanced for loop
		 *  using keySet and get() method
		 *  using forEach with lambda
		 *  
		 *  13. How do you remove mapping, while iterating over HashMap?
		 *  remove() method
		 *  
		 *  14. In which order mappings are stored in Hashmap?
		 *  Random order. It does not maintains insertion order.
		 *  When you iterate, you may get a different order every time you iterate.
		 *  
		 *  15. Can you sort HashMap in java?
		 *  No, it does not maintain insertion order.
		 *  But you can convert to linkedHashMap, which maintains insertion order.
		 *  Also SortedMap can be used
		 *  
		 *  16. What is load factor in HashMap?
		 *  Its a number which controls resizing of hashMap.
		 *  When the number of elements cross the load factor 0.75, 
		 *  that is when it becomes more than 75% full, then resizing triggers which involves array copy
		 *  
		 *  17. How resizing happens in HashMap?
		 *  Based on load factor
		 *  
		 *  18. Limit of HashMap?
		 *  There is no limit
		 *  
		 *  19. Difference between capacity and size
		 *  Capacity is how many entries Hashmap can store
		 *  Size is how many physical entries are present
		 *  
		 *  20. When 2 different keys return the same hashcode?
		 *  Collision happens and a new node will be created for the other hashcode
		 *  Entries will be stored in the form of linked list
		 *  
		 *  
		 *  
		 *  
		 */

	}

}
