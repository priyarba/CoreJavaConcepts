package COLLECTIONS;

public class P14_LinkedListConcept {
	//How to create your own linkedLsit
	Node head;
	
	class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
			next = null;
		}
	}
	
	public void printMyLinkedList() {
		Node n = head;
		while(n!=null) {
			System.out.println(n.data);
			n=n.next;
		}
	}

	public static void main(String[] args) {
		
		P14_LinkedListConcept ll = new P14_LinkedListConcept();
		
		Node first = ll.new Node(10);
		ll.head = first;
		
		Node second = ll.new Node(20);
		first.next = second;
		
		Node third = ll.new Node(30);
		second.next = third;
		
		ll.printMyLinkedList();
		
		
		
		
		
		//2 types of linkedList
		//1. Singley LinkedList
		//2. Doubley LinkedList
		
		//1. SingleyLinkedList
		
		/* Each node has 2 parts
		 * 1st part stores data; 2nd part stores reference of next node
		 * 1st node is the head and 2nd last node is the tail
		 * Last node is always pointing to null
		 * 
		 */

	}

}
