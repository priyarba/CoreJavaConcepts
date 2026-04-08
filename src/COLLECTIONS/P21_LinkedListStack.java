package COLLECTIONS;

public class P21_LinkedListStack {
	
	Node head;
	
	class Node{
		int value;
		Node next;
	}
	
	//Constructor
	
	P21_LinkedListStack(){
		head = null;
	}
	
	//Push: add value to the beginning of the list
	public void push(int value) {
		
		Node extraHead = head;
		head = new Node();
		head.value = value;
		head.next = extraHead;
	}
	
	public int pop() {
		if(head == null) {
			System.out.println("stack is empty");
		}
		
		int value = head.value;
		head = head.next;
		return value;
	}
	
	//print all the values from stack
	public static void printList(Node head) {
		Node temp = head;
		while(temp!= null) {
			System.out.println(temp.value + " ");
			temp = temp.next;
		}
	}
	

	public static void main(String[] args) {
		P21_LinkedListStack lls = new P21_LinkedListStack();
		//System.out.println(lls.pop()); // stack is empty
		
		lls.push(10);
		lls.push(20);
		lls.push(30);
		lls.push(60);
		lls.push(90);
		
		System.out.println(lls.pop()); //90 //LIFO
		System.out.println(lls.pop()); //60
		
		lls.push(45);
		System.out.println(lls.pop()); //45

		printList(lls.head);
	}

}
