package COLLECTIONS;

import java.util.PriorityQueue;

public class P23_PriorityQueueTest {

	public static void main(String[] args) {
		PriorityQueue<Integer> pr = new PriorityQueue<Integer>();
		
		pr.add(750);
		pr.add(900);
		pr.add(500);
		pr.add(100);
		
		System.out.println(pr.size()); //4

	}

}
