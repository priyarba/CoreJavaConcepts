package COLLECTIONS;

public class P20_StackImplementation {
	
	int size;
	int arr[];
	int top;
	
	P20_StackImplementation(int size){
		this.size = size;
		this.arr = new int[size];
		this.top = -1;
		
		//time complexity of all the methods is O(1)
	}
	
	public int pop() {
		if(!isEmpty()) {
			int returnedTop = top;
			top--;
			System.out.println("poped element : " + arr[returnedTop]);
			return arr[returnedTop];
		}
		else {
			System.out.println("Stack is empty");
			return -1;
		}
	}
	
	public void push(int element) {
		if(!isFull()) {
			top++;
			arr[top]=element;
			System.out.println("Pushed Element : " + element);
		}
		else {
			System.out.println("Stack is full now");
		}
	}
	
	public int peek() {
		if(!this.isEmpty()) {
			return arr[top];
		}
		else {
			System.out.println("Stack is empty");
			return -1;
		}
	}
	
	public boolean isEmpty() {
		return (top==-1);
	}
	
	public boolean isFull() {
		return (size-1==top);
	}
	
	

	public static void main(String[] args) {
		P20_StackImplementation stack = new P20_StackImplementation(10);
		stack.pop();
		
		System.out.println("--------------------");
		
		stack.push(100);
		stack.push(200);
		stack.push(300);
		stack.push(400);
		
		System.out.println(stack.peek()); //peek will tell you wht data present on top node
		//400
		
		System.out.println("---------------------");
		
		stack.pop(); //400
		stack.pop(); //300

	}

}
