package COLLECTIONS;

public class P22_QueueArrayImplementation {
	
	//FIFO concept:

	int capacity;
	int queueArr[];
	int front;
	int rear;
	int currentSize;

	P22_QueueArrayImplementation(int sizeOfQueue) {

		this.capacity = sizeOfQueue;
		front = 0;
		rear = -1;
		queueArr = new int[this.capacity];

	}
	
	
    /*
     * this element is used to add element in the queue
     */
	public void enqueue(int data) {
		if(isFull()) {
			System.out.println("Queue is full, cannot insert the data");
		}
		else {
			rear++;
			if(rear == capacity-1) {
				rear=0;
			}
			queueArr[rear] = data;
			currentSize++;
			System.out.println(data + "added to the queue");
		}
	}
	
	/*
	 * this element is used to remove the element from the front of the queue
	 */
	public void dequeue() {
		if(isEmpty()) {
			System.out.println("Queue is empty, you cannot delete any elements");
		}
		else {
			front++;
			if(front == capacity-1) {
				System.out.println(queueArr[front-1] + "removed from the queue");
				front=0;
			}
			else {
				System.out.println(queueArr[front-1] + "removed from the queue");
			}
			currentSize--; 
		}
	}
	
	

	public boolean isFull() {
		if (currentSize == capacity) {
			return true;
		}
		return false;
	}
	
	public boolean isEmpty() {
		if(currentSize == 0) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {

		P22_QueueArrayImplementation obj = new P22_QueueArrayImplementation(10);
		//upto size 10 it behaves as queue; after that it behaves as normal array
		
		obj.enqueue(10);
		obj.enqueue(20);
		
		obj.dequeue(); //10
		
		obj.enqueue(30);
		obj.enqueue(40);
		obj.enqueue(50);
		obj.enqueue(60);
		
		obj.dequeue(); //20
		obj.dequeue(); //30
	}

}
