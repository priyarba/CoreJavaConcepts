package COLLECTIONS;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListIteration_Part6 {

	public static void main(String[] args) {
		
		ArrayList<String> tvSeries = new ArrayList<String>();
		tvSeries.add("Game of Thrones");
		tvSeries.add("Prision Break");
		tvSeries.add("Breaking Bad");
		tvSeries.add("The walking dead");
		tvSeries.add("The Big Bang Theory");
		
		//1. Using Java 8 with forEach loop and lambda expression
		
		tvSeries.forEach(shows ->{
			System.out.println(shows);
		});
		
		System.out.println("------------------");
		
		//2. Using iterator
		System.out.println("------Using Iterator -------------");
		
		Iterator<String> it=tvSeries.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//3. Using iterator and Java 8 with lambda and  forEachRemaining() method
		System.out.println("----Using iterator and Java 8 forEachRemaining() method-----");
		
		it = tvSeries.iterator();
		it.forEachRemaining(shows ->{
			System.out.println(shows);
		});
		
		//4. Using forEach loop
		System.out.println("---Using forEach loop----");
		
		for(String shows: tvSeries ) {
			System.out.println(shows);
		}
		
		//5. Using for loop with order/index:
		System.out.println("-----Using for loop with order/index------");
		
		for(int i=0;i<tvSeries.size();i++) {
			System.out.println(tvSeries.get(i));
		}
		
		//6. Using a listIterator() to traverse in both the direction
		System.out.println("----Using List Iterator-----");
		
		ListIterator<String> list = tvSeries.listIterator(tvSeries.size());
		while(list.hasPrevious()) {
			System.out.println(list.previous());
		}
	}

}
